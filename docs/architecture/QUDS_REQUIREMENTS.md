# Compiler dependency

Quds 535c5c7 generated consuming interpolation calls for borrowed leading strings. ASan reproduced use-after-free during repeated service log updates. The compiler now retains borrowed and scope-cleaned string operands and joins two owned operands. Conformance 08 exercises aliasing and a temporary RHS.

List literals containing classes emitted pointer-to-pointer-to-const parameters incompatible with mutable class references. Qualify each list slot instead. Conformance 13 checks identity through two aliases. Rebuild compiler and runtime together. No Buraq-specific language features were added.
