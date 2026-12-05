package com.example.pollai.produzione;

import com.example.pollai.pollaio.Gallina;
import com.example.pollai.pollaio.Pollaio;
import com.example.pollai.utente.Utente;
import com.example.pollai.utente.UtenteService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProduzioneControllerTest {

    private static final long USER_ID = 7L;
    private static final String PREDICTION_URL = "http://uova-service:8050/predizione";

    @Mock
    private ProduzioneService produzioneService;

    @Mock
    private UtenteService utenteService;

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private HttpSession session;

    @Mock
    private HttpServletRequest request;

    @Mock
    private RedirectAttributes redirectAttributes;

    @InjectMocks
    private ProduzioneController controller;

    private Utente sessionUser;
    private Utente dbUser;
    private Pollaio pollaio;

    @BeforeEach
    void setUp() {
        sessionUser = new Utente();
        sessionUser.setId(USER_ID);

        dbUser = new Utente();
        dbUser.setId(USER_ID);

        pollaio = new Pollaio();
        pollaio.setQuantity(2);
        dbUser.setPollaio(pollaio);
    }

    /** Simula un utente presente in sessione e nel database. */
    private void loggedIn() {
        when(session.getAttribute("user")).thenReturn(sessionUser);
        when(utenteService.getUtenteById(USER_ID)).thenReturn(Optional.of(dbUser));
    }

    private Gallina gallina() {
        return new Gallina("Livornese", 12, 2, pollaio);
    }

    // ---------------------------------------------------------------- /accesso-produzione

    @Test
    void produzioneRedirectsToConfigurationWhenUserHasNoHenhouse() {
        dbUser.setPollaio(null);
        loggedIn();

        assertEquals("configura-pollaio", controller.produzione(session));

        verify(produzioneService, never()).createProduzione(any());
        verify(session, never()).setAttribute(anyString(), any());
    }

    @Test
    void produzioneRedirectsToConfigurationWhenHenhouseIsEmpty() {
        pollaio.setQuantity(0);
        loggedIn();

        assertEquals("configura-pollaio", controller.produzione(session));

        verify(produzioneService, never()).createProduzione(any());
        verify(session, never()).setAttribute(anyString(), any());
    }

    @Test
    void produzioneCreatesProductionDataWhenMissing() {
        final DatiProduzione created = new DatiProduzione();
        loggedIn();
        when(produzioneService.createProduzione(pollaio)).thenReturn(created);

        assertEquals("gestione-produzione", controller.produzione(session));

        assertSame(created, pollaio.getProduzione());
        assertSame(pollaio, dbUser.getPollaio());
        verify(session).setAttribute("user", dbUser);
    }

    @Test
    void produzioneReusesExistingProductionData() {
        final DatiProduzione existing = new DatiProduzione();
        pollaio.setProduzione(existing);
        loggedIn();

        assertEquals("gestione-produzione", controller.produzione(session));

        assertSame(existing, pollaio.getProduzione());
        verify(produzioneService, never()).createProduzione(any());
        verify(session).setAttribute("user", dbUser);
    }

    // ---------------------------------------------------------------- /inserisci-uova

    @Test
    void inserisciUovaStoresEggsAndRedirectsToReferer() {
        final DatiProduzione current = new DatiProduzione();
        final DatiProduzione updated = new DatiProduzione();
        pollaio.setProduzione(current);
        loggedIn();
        when(request.getHeader("Referer")).thenReturn("/accesso-produzione");
        when(produzioneService.aggiornaUovaGiorno(5, current, LocalDate.of(2025, 3, 10)))
                .thenReturn(updated);

        final String view = controller.inserisciUova("2025-03-10", 5, request, session);

        assertEquals("redirect:/accesso-produzione", view);
        assertSame(updated, pollaio.getProduzione());
        verify(session).setAttribute("user", dbUser);
    }

    @Test
    void inserisciUovaRedirectsToHomeWithoutReferer() {
        final DatiProduzione current = new DatiProduzione();
        pollaio.setProduzione(current);
        loggedIn();
        when(request.getHeader("Referer")).thenReturn(null);
        when(produzioneService.aggiornaUovaGiorno(eq(1), eq(current), any(LocalDate.class)))
                .thenReturn(current);

        assertEquals("redirect:/", controller.inserisciUova("2025-03-10", 1, request, session));
    }

    // ---------------------------------------------------------------- /archivio-produzione

    @Test
    void archivioUsesThreeMonthsWindow() {
        archivioAndAssertWindow("3 months", LocalDate.now(ZoneOffset.UTC).minusMonths(3));
    }

    @Test
    void archivioUsesOneMonthWindow() {
        archivioAndAssertWindow("1 month", LocalDate.now(ZoneOffset.UTC).minusMonths(1));
    }

    @Test
    void archivioDefaultsToOneYearWindow() {
        archivioAndAssertWindow("1 year", LocalDate.now(ZoneOffset.UTC).minusYears(1));
    }

    private void archivioAndAssertWindow(final String category, final LocalDate expectedStart) {
        final DatiProduzione production = new DatiProduzione();
        pollaio.setProduzione(production);
        loggedIn();
        when(request.getHeader("Referer")).thenReturn("/archivio");
        when(produzioneService.getProduzionePeriodo(expectedStart, production)).thenReturn(42);

        final String view = controller.archivioProduzione(category, session, request, redirectAttributes);

        assertEquals("redirect:/archivio", view);
        verify(redirectAttributes).addFlashAttribute(
                "archivio", "The eggs produced in the last " + category + " are 42");
    }

    @Test
    void archivioRedirectsToHomeWithoutReferer() {
        final DatiProduzione production = new DatiProduzione();
        pollaio.setProduzione(production);
        loggedIn();
        when(request.getHeader("Referer")).thenReturn(null);
        when(produzioneService.getProduzionePeriodo(any(LocalDate.class), eq(production))).thenReturn(0);

        assertEquals("redirect:/",
                controller.archivioProduzione("1 month", session, request, redirectAttributes));
        verify(redirectAttributes).addFlashAttribute(
                "archivio", "The eggs produced in the last 1 month are 0");
    }

    // ---------------------------------------------------------------- /predizione-produzione

    @Test
    void predizioneMultipliesByThreeForThreeMonths() throws Exception {
        assertPrediction("3 months", 10, 30);
    }

    @Test
    void predizioneKeepsMonthlyValueForOneMonth() throws Exception {
        assertPrediction("1 months", 10, 10);
    }

    @Test
    void predizioneMultipliesByTwelveForOneYear() throws Exception {
        assertPrediction("1 year", 10, 120);
    }

    @Test
    void predizioneKeepsRawValueForUnknownCategory() throws Exception {
        assertPrediction("whatever", 10, 10);
    }

    private void assertPrediction(final String category, final int rawPrediction, final int expected)
            throws Exception {
        final Gallina g1 = gallina();
        final Gallina g2 = gallina();
        pollaio.setGalline(new ArrayList<>(List.of(g1, g2)));
        loggedIn();
        when(request.getHeader("Referer")).thenReturn("/predizione");
        when(restTemplate.postForObject(eq(PREDICTION_URL), any(HttpEntity.class), eq(String.class)))
                .thenReturn("{\"prediction\": " + rawPrediction + "}");

        final String view = controller.predizioneProduzione(
                category, "mais", 25, session, request, redirectAttributes);

        assertEquals("redirect:/predizione", view);
        verify(redirectAttributes).addFlashAttribute("predizione",
                "The eggs that will be produces in the next " + category + " are " + expected);
    }

    @Test
    void predizioneSendsHensWithFeedAndTemperatureAsJson() throws Exception {
        final Gallina g1 = gallina();
        final Gallina g2 = gallina();
        pollaio.setGalline(new ArrayList<>(List.of(g1, g2)));
        loggedIn();
        when(request.getHeader("Referer")).thenReturn(null);
        when(restTemplate.postForObject(eq(PREDICTION_URL), any(HttpEntity.class), eq(String.class)))
                .thenReturn("{\"prediction\": 4}");

        final String view = controller.predizioneProduzione(
                "1 months", "grano", 18, session, request, redirectAttributes);

        assertEquals("redirect:/", view);
        assertEquals("grano", g1.getMangime());
        assertEquals("grano", g2.getMangime());
        assertEquals(18f, g1.getTemperatura());
        assertEquals(18f, g2.getTemperatura());

        @SuppressWarnings("unchecked")
        final ArgumentCaptor<HttpEntity<List<Gallina>>> captor = ArgumentCaptor.forClass(HttpEntity.class);
        verify(restTemplate).postForObject(eq(PREDICTION_URL), captor.capture(), eq(String.class));
        assertEquals(MediaType.APPLICATION_JSON, captor.getValue().getHeaders().getContentType());
        assertEquals(List.of(g1, g2), captor.getValue().getBody());
    }

    @Test
    void predizionePropagatesInvalidJsonFromPredictionService() {
        pollaio.setGalline(new ArrayList<>(List.of(gallina())));
        loggedIn();
        when(request.getHeader("Referer")).thenReturn("/predizione");
        when(restTemplate.postForObject(eq(PREDICTION_URL), any(HttpEntity.class), eq(String.class)))
                .thenReturn("not-json");

        assertThrows(com.fasterxml.jackson.core.JsonProcessingException.class,
                () -> controller.predizioneProduzione(
                        "1 year", "mais", 20, session, request, redirectAttributes));

        verify(redirectAttributes, never()).addFlashAttribute(anyString(), any());
    }
}