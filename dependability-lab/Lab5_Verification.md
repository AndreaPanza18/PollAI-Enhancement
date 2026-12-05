# Lab 5: Formal Verification with JML

To check and verify some selected properties of the code, we used JML annotations with Extended Static Checker (ESC) for static analysis and Runtime Assertion Checking (RAC) for runtime analysis.

## JML Verification Procedure

The formal verification was defined on 10 annotated classes (8 entities and 2 services):
- `Cibo.java`;
- `Farmaco.java`;
- `Magazzino.java`;
- `Notifica.java`;
- `Gallina.java`;
- `Pollaio.java`;
- `DatiProduzione.java`;
- `Utente.java`;
- `UtenteService.java`;
- `MagazzinoService.java`.


After installing the OpenJML tool, we followed an increasal iterative method to define the annotations to add or remove:
1. We wrote some minimal annotations for `UtenteService.java` class, letting the tool teach us the classes to verify. We annotated each method with:
```c
/*@ public behavior
@     requires <minimal requirement>
@     assignable \everything;
@     ensures \result != null;
@     signals_only RuntimeException;
@*/
```
2. We executed the ESC check on `UtenteService.java`, obtaining a list of classes and methods to annotate, with a detailed list of validation errors.
3. We issued each point of the list, adding basic annotations to each of the reported classes.
4. We re-executed the ESC check on the service, obtaining a new (often longer) list of issues to resolve.
5. Once the ESC check showed no more validation errors, we implemented detailed annotations on the dependency classes (entities);
6. We executed the ESC check on each individual dependency class, issuing any validation error;
7. We detailed the service annotations and re-executed the ESC check on it, issuing any new validation error;
8. We executed the RAC check, ensuring no runtime issues are present;
9. We repeated the same procedure for `MagazzinoService.java`, until the static analysis showed no verification errors.

## Specifications

The annotations we used can be grouped into the following macro-categories:

1. Nullity annotations - which references are allowed to be `null`
2. Visibility annotations - expose private fields to the specifications
3. Class invariants - properties that must always hold for every object
4. Method contracts - what a method requires, guarantees, modifies and throws
5. Purity - marks side-effect free methods, so they can be used in specifications
6. Special expressions - JML keywords for the clauses (`\result`, `\nothing`, `\invariant_for`, `==>`)
7. Inline assertions - properties assumed or checked inside the method body
8. Arithmetic mode - mathematical integer arithmetic, with no overflow errors
9. Tool directives - exclude from the ESC check methods that depend on unspecified libraries

## Results

### ESC
The static analysis is invoked by using the flag `-esc` on each of the annotated classes.

All verification errors have been resolved, the check can be confirmed with the script `.\scripts\Lab5.ps1 -Mode ESC`.

### RAC
The runtime analysis is invoked by using the flag `-rac` on a predefined `RacDriver.java` class.

- The `setNotifica()` method was excluded from runtime analysis with RAC due to `code_bigint_math` requiring a runtime class not present in OpenJML 21.

All verification errors have been resolved, the check can be confirmed with the script `.\scripts\Lab5.ps1 -Mode RAC`.

## Conclusions

The JML formal verification must be taken in incremental steps, starting from the lowest level (entities with no dependencies) and gradually annotating complex classes.
