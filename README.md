# gUFO XQuery 3.1

Namespace `https://hiltonroscoe.com/ns/gufo/xquery#`. Turtle prefix `xquery31`.

The pinned edition is XQuery 3.1: An XML Query Language, W3C Recommendation 21 March 2017, in `references/REC-xquery-31-20170321.html`. The clause map is `docs/clause-map.md`.

The spine imports gUFO, markup, the XDM 3.1 owner, and the XPath 3.1 owner. It declares no domain class. Domain classes are in `ontology/language.ttl`. A sequence is `xdm:Sequence`. A node is `xdm:Node`. An expression that XPath 3.1 already defines stays in that ontology.

A query run is an event. The query text is not that event. A query and a function declaration align with the element that spells them. XQueryX is that alignment. The formal semantics recommendation is a citation and is not axiomatized.

XML 1.0 and Namespaces fail the edition test and are not imported. XPath 1.0, 16 November 1999, matches the modeled edition. It is not imported, because the result-type and node-set axioms are false of a query body. The alignment is in `ontology/alignment.ttl`.

## Gate

```powershell
.\ci\gate.ps1
```

On this machine, `JAVA_HOME` must point at a JDK 25 and `./mvnw test` is the same gate. Sibling checkouts supply the imports. `ci/upstream.lock` pins those commits. When the siblings are not next to this repository, pass `-Dsibling.root` to the directory that contains them.

Definitions in the Turtle are original wording. `xquery31:specQuote` is declared and unused.

## Layout

```
references/                         pinned recommendation
ontology/foundational.ttl           spine, no domain class
ontology/language.ttl               query, modules, XQuery expressions, run
ontology/language-abox.ttl          examples
ontology/alignment.ttl              markup:alignsWith, including XQueryX
ontology/references.ttl             citation records
ontology/clauses.ttl                leaf manifest
ontology/coverage.ttl               one entry per leaf
cq/foundational-cq.ttl              competency questions
eventb/query-processing/            analysis before the run
eventb/try-catch/                   try, then a catch enabled only after a listed error
eventb/behavior-coverage.ttl        setters, constructors, validate, namespaces, rejections
eventb/<development>/               one context, one abstract machine, one flag refinement
```

`eventb/` is not imported by the spine or by `ontology/language.ttl`. The gate file list does not load it. The Event-B coverage vocabulary is `https://hiltonroscoe.com/ns/gufo/eventb-coverage#`, artifact `com.hiltonroscoe.gufo:gufo-eventb-coverage`. Registries under `eventb/` import that IRI. This repository does not carry a copy.

## Event-B

The spine `https://hiltonroscoe.com/ns/gufo/xquery#` declares no domain class, so no machine is published at that IRI. Domain classes are in `ontology/language.ttl`, whose document IRI is `https://hiltonroscoe.com/ns/gufo/xquery#language`. A behavioral transition of a class in that document is a Camille context, an abstract machine, and a concrete flag refinement under `eventb/`. Markup, XDM 3.1, and XPath 3.1 already have their machines. XPath 3.1 main is `7c2b479e04bf8927ba017f2eb94a06944399ba9c`. This repository uses imported classes as carriers and does not restate those machines.

A formula that `EventBText` rejects is copied into `eventb/behavior-coverage.ttl` with the rejection text. The rejected formula is not replaced by a boolean flag. Analysis before the run, the optional-feature guards, and try/catch stay in `eventb/query-processing/` and `eventb/try-catch/`.

### Developments

- `eventb/boundary-space/`
- `eventb/computed-attribute/`
- `eventb/computed-comment/`
- `eventb/computed-element/`
- `eventb/computed-namespace/`
- `eventb/computed-pi/`
- `eventb/construction-mode/`
- `eventb/copy-namespaces/`
- `eventb/direct-element/`
- `eventb/document-constructor/`
- `eventb/element-namespace/`
- `eventb/element-namespace-absent/`
- `eventb/empty-order/`
- `eventb/function-namespace/`
- `eventb/function-namespace-absent/`
- `eventb/ordered-expr/`
- `eventb/ordering-declaration/`
- `eventb/other-direct/`
- `eventb/text-constructor/`
- `eventb/unordered-expr/`
- `eventb/validate-expr/`

Each directory holds one context, one abstract machine, and one concrete machine that refines it. The flag's gluing invariant is `phase=chosen⇔applied=TRUE`, `phase=absent⇔cleared=TRUE`, or `phase=failed⇔failedFlag=TRUE`, depending on the after-state. Policy individuals are the language-module enumerations, copied with no member added or dropped. Phase constants are machine state. Constructors and validate use one `xdm:Node` carrier and keep the constructor distinct from the node.

### Clauses with no new machine

Clauses whose behavior is already the query-processing or try-catch development are `1`, `2.2.3.1`, `2.2.3.2`, `2.3.1`, `2.3.3`, `3.17`, `5.2.1`, `5.2.4`, and `5.2.6`. Concatenation of the query result is recorded on `2.2.3.2` and does not change the run event.

Clauses whose natural formula was rejected, so they have a recorded row and no machine, include the duplicate-setter conditions, FLWOR tuple-stream stages, string-constructor concatenation, switch and typeswitch values, module-namespace union, variable-binding union, and the picture assignment of a decimal format. The rejection text is in `eventb/behavior-coverage.ttl`.

Clauses with no single after-state are recorded as unresolved: `2.2.2`, `2.3.4`, `3.12.2` in unordered mode, `3.13` for node order, `3.15` and `3.18.2` for errors before the effective case, `3.22`, `4.1`, `4.5` when the URI is relative, `4.12.1`, `4.12.3`, `4.18` for an external function, `A.2.3.1`, `A.2.3.2`, and `D`.

Clauses whose after-state lies outside the import closure are recorded as not imported: schema classes at `https://hiltonroscoe.com/ns/gufo/xsd11-structures#`, serialization at `https://hiltonroscoe.com/ns/gufo/serialization#`, and the function library at `https://hiltonroscoe.com/ns/gufo/xpath-functions#`.

XPath, XDM, and markup clauses keep the classification row in `eventb/obligations-coverage.ttl`. The transition, where that repository has one, is named in `eventb/behavior-coverage.ttl` as not restated.

Error-code registries stay classifications: `2.3.2` and `F`. One code is not one event. Disablement that this translator can express is already a guard on analysis or on try/catch. A cardinality or negation guard that the translator rejects is a recorded formula, not a flag on those events.

### Clause by clause

- `1` Clause 1 is the carrier set of queries in the query-processing context. The query stays distinct from query analysis and from the run.
- `2.1.1` The language module says 'The static context of an XQuery module. It has every component of an XPath 3.1 static context, and it also carries boundary space, construction, ordering, empty order, and copy-namespaces.'. The clause also names xquery31:BoundarySpacePolicy, xquery31:ConstructionMode, xquery31:OrderingMode, xquery31:EmptyOrderMode, xquery31:CopyNamespacesMode. Boundary space, construction, ordering, empty order, and copy-namespaces are closed enumerations on that context. A closed enumeration stays in OWL.
- `2.1.2` The language module says 'The dynamic context of an XQuery evaluation. It refers to one XQuery static context and one focus, and it carries the documents, collections, date, and timezone available while a query runs.'. The dynamic context refers to one static context and one focus. Those links are functional. They are not a before-state and an after-state.
- `2.2.1` Construction of an instance is the XDM infoset-construction machine. This repository does not restate it. The row is xquery31:Behavior-not-restated-infoset.
- `2.2.2` The schema edition used to build an instance is implementation-defined between the cited structures editions, so the clause names no single after-state. The row is xquery31:Behavior-unresolved-schema-edition. No schema type is declared in this namespace. https://hiltonroscoe.com/ns/gufo/xsd11-structures# is not imported. The row is xquery31:Behavior-not-imported-schema-edition.
- `2.2.3.1` Static analysis is the query-processing machine. It is enabled from idle and ends analyzed or failed.
- `2.2.3.2` The run is the query-processing machine, enabled only from analyzed. Concatenation of the result sequence is the rejected formula xquery31:Behavior-reject-query-result.
- `2.2.4` Serialization is not imported. The recorded row is xquery31:Behavior-not-imported-serialization.
- `2.2.5` Consistency constraints are pairwise identities of context components. They stay a classification, with no separate machine.
- `2.3.1` A static error raised by analysis is the flag refinement of the query-processing machine.
- `2.3.2` Error codes are a registry of names. One class per code would not state the condition, which is a dynamic check rather than a taxonomic split. The classification stays in eventb/obligations-coverage.ttl.
- `2.3.3` Dynamic-error propagation for try/catch is the try-catch development. The caught error stays xpath31:DynamicError.
- `2.3.4` An optimizer may raise a dynamic error early or leave it unraised when the value is not needed, so the clause names no single after-state. The row is xquery31:Behavior-unresolved-optimizer.
- `2.4.1` Document order of co-existing nodes stays a shape. The XDM precedes relation is not restated. The row is xquery31:Behavior-not-restated-document-order.
- `2.4.2` The clause is addressed by xpath31:Atomization. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-0.
- `2.4.3` The effective boolean value is a procedure of https://hiltonroscoe.com/ns/gufo/xpath-functions#, which is not imported. The row is xquery31:Behavior-not-imported-functions-ebv.
- `2.4.4` The language module says 'The dynamic context of an XQuery evaluation. It refers to one XQuery static context and one focus, and it carries the documents, collections, date, and timezone available while a query runs.'. The classification stays in eventb/obligations-coverage.ttl.
- `2.4.5` The clause is addressed by xpath31:UriLiteral. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-1.
- `2.4.6` The clause is addressed by xpath31:RelativeUriResolution, xpath31:StaticBaseUri. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-2.
- `2.5.1` Predefined schema types stay in https://hiltonroscoe.com/ns/gufo/xsddt#. xs:untyped and xs:untypedAtomic stay in https://hiltonroscoe.com/ns/gufo/xdm#. This module does not redeclare them. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `2.5.2` Namespace-sensitive types are datatypes of https://hiltonroscoe.com/ns/gufo/xsddt#. This module does not declare a second QName class. The classification stays in eventb/obligations-coverage.ttl.
- `2.5.3` The typed value and the string value are accessors of an XDM node. They stay with https://hiltonroscoe.com/ns/gufo/xdm# and are not redeclared. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `2.5.4` The clause is addressed by xpath31:SequenceType. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-3.
- `2.5.5.1` Sequence-type matching is an item-by-item procedure. The type is xpath31:SequenceType. OWL 2 DL does not state the occurrence indicator or the test grammar. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `2.5.5.2` Sequence-type matching is an item-by-item procedure. The type is xpath31:SequenceType. OWL 2 DL does not state the occurrence indicator or the test grammar. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `2.5.5.3` Sequence-type matching is an item-by-item procedure. The type is xpath31:SequenceType. OWL 2 DL does not state the occurrence indicator or the test grammar. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `2.5.5.4` Sequence-type matching is an item-by-item procedure. The type is xpath31:SequenceType. OWL 2 DL does not state the occurrence indicator or the test grammar. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `2.5.5.5` Sequence-type matching is an item-by-item procedure. The type is xpath31:SequenceType. OWL 2 DL does not state the occurrence indicator or the test grammar. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `2.5.5.6` Sequence-type matching is an item-by-item procedure. The type is xpath31:SequenceType. OWL 2 DL does not state the occurrence indicator or the test grammar. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `2.5.5.7` Sequence-type matching is an item-by-item procedure. The type is xpath31:SequenceType. OWL 2 DL does not state the occurrence indicator or the test grammar. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `2.5.5.8` Sequence-type matching is an item-by-item procedure. The type is xpath31:SequenceType. OWL 2 DL does not state the occurrence indicator or the test grammar. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `2.5.5.9` Sequence-type matching is an item-by-item procedure. The type is xpath31:SequenceType. OWL 2 DL does not state the occurrence indicator or the test grammar. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `2.5.6.1` Subtype judgements are inference rules. They are not OWL subclass axioms. The XQuery 1.0 and XPath 2.0 Formal Semantics recommendation is a citation and is not axiomatized. The classification stays in eventb/obligations-coverage.ttl.
- `2.5.6.2` Subtype judgements are inference rules. They are not OWL subclass axioms. The XQuery 1.0 and XPath 2.0 Formal Semantics recommendation is a citation and is not axiomatized. The classification stays in eventb/obligations-coverage.ttl.
- `2.5.6.3` Subtype judgements are inference rules. They are not OWL subclass axioms. The XQuery 1.0 and XPath 2.0 Formal Semantics recommendation is a citation and is not axiomatized. The classification stays in eventb/obligations-coverage.ttl.
- `2.5.7` xs:error stays a datatype of https://hiltonroscoe.com/ns/gufo/xsddt#. This module does not redeclare it. The classification stays in eventb/obligations-coverage.ttl.
- `2.6` A comment is a lexical mark between tokens. The comment grammar is not an OWL class, and a comment is not a query. The classification stays in eventb/obligations-coverage.ttl.
- `3.1.1` The clause is addressed by xpath31:Literal. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-4.
- `3.1.2` The clause is addressed by xpath31:VariableReference. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-5.
- `3.1.3` Parentheses group an expression. The grouped expression is xpath31:Expression. A parenthesis token is not a second expression class. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `3.1.4` The clause is addressed by xpath31:ContextItemExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-6.
- `3.1.5.1` The clause is addressed by xpath31:FunctionCall, xpath31:DynamicFunctionCall. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-7.
- `3.1.5.2` Function conversion is a procedure of the function library at https://hiltonroscoe.com/ns/gufo/xpath-functions#. It is not a subclass of the call. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `3.1.5.3` Function coercion is a procedure of the function library. The function item stays xdm:FunctionItem and is not redeclared. The classification stays in eventb/obligations-coverage.ttl.
- `3.1.6` The clause is addressed by xpath31:NamedFunctionReference. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-8.
- `3.1.7` The clause is addressed by xpath31:InlineFunctionExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-9.
- `3.1.8` The clause is addressed by xpath31:EnclosedExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-10.
- `3.2.1` The clause is addressed by xpath31:FilterExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-20.
- `3.2.2` The clause is addressed by xpath31:DynamicFunctionCall. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-21.
- `3.3.1.1` The clause is addressed by xpath31:PathExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-23.
- `3.3.2.1` The clause is addressed by xpath31:Axis. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-24.
- `3.3.2.2` The clause is addressed by xpath31:NodeTest. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-25.
- `3.3.3` The clause is addressed by xpath31:Predicate. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-26.
- `3.3.4` Unabbreviated syntax spells the same axis step as xpath31:Step. The spelling is not a second step class. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `3.3.5` Abbreviated syntax spells the same axis step as xpath31:Step. The abbreviation is not a second step class. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `3.4.1` The clause is addressed by xpath31:SequenceExpression, xdm:Sequence. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-27.
- `3.4.2` The clause is addressed by xpath31:NodeCombination. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-28.
- `3.5` The clause is addressed by xpath31:ArithmeticExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-29.
- `3.6` The clause is addressed by xpath31:StringConcatenationExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-30.
- `3.7.1` The clause is addressed by xpath31:ValueComparison. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-31.
- `3.7.2` The clause is addressed by xpath31:GeneralComparison. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-32.
- `3.7.3` The clause is addressed by xpath31:NodeComparison. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-33.
- `3.8` The clause is addressed by xpath31:LogicalExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-34.
- `3.9.1.1` The direct element constructor yields an xdm:Node or fails. That transition is eventb/direct-element/. EventBText rejects it: not Event-B text at '∪' in attrs ≔ attrs ∪ {attr} The row is xquery31:Behavior-reject-attrs.
- `3.9.1.2` The direct element constructor yields an xdm:Node or fails. That transition is eventb/direct-element/. EventBText rejects it: not Event-B text at '∪' in ns ≔ ns ∪ {binding} The row is xquery31:Behavior-reject-ns-attr.
- `3.9.1.3` The direct element constructor yields an xdm:Node or fails. That transition is eventb/direct-element/. EventBText rejects it: not Event-B text at '⌢' in content ≔ left ⌢ right The row is xquery31:Behavior-reject-content. EventBText rejects it: not Event-B text at '⌢' in content ≔ enclosed ⌢ literal The row is xquery31:Behavior-reject-enclosed. EventBText rejects name ≔ expand(qname): has unknown operator expand The row is xquery31:Behavior-reject-expand.
- `3.9.1.4` The direct element constructor yields an xdm:Node or fails. That transition is eventb/direct-element/. EventBText rejects text ≔ strip(text): has unknown operator strip The row is xquery31:Behavior-reject-strip.
- `3.9.2` The other direct constructor yields an xdm:Node or fails. That transition is eventb/other-direct/.
- `3.9.3.1` The computed element constructor yields an xdm:Node or fails. That transition is eventb/computed-element/. EventBText rejects name ≔ expand(qname): has unknown operator expand The row is xquery31:Behavior-reject-computed-expand. EventBText rejects it: not Event-B text at '⌢' in content ≔ left ⌢ right The row is xquery31:Behavior-reject-computed-content.
- `3.9.3.2` The computed attribute constructor yields an xdm:Node or fails. That transition is eventb/computed-attribute/. EventBText rejects name ≔ expand(qname): has unknown operator expand The row is xquery31:Behavior-reject-attribute-expand.
- `3.9.3.3` The document node constructor yields an xdm:Node or fails. That transition is eventb/document-constructor/. EventBText rejects it: not Event-B text at '⌢' in content ≔ left ⌢ right The row is xquery31:Behavior-reject-document-content.
- `3.9.3.4` The text node constructor yields an xdm:Node or fails. That transition is eventb/text-constructor/. EventBText rejects it: not Event-B text at '-' in result ≔ string-join(parts) The row is xquery31:Behavior-reject-text-join.
- `3.9.3.5` The computed processing-instruction constructor yields an xdm:Node or fails. That transition is eventb/computed-pi/.
- `3.9.3.6` The computed comment constructor yields an xdm:Node or fails. That transition is eventb/computed-comment/.
- `3.9.3.7` The computed namespace constructor yields an xdm:Node or fails. That transition is eventb/computed-namespace/.
- `3.9.4` EventBText rejects it: not Event-B text at '∪' in ns ≔ ns ∪ {binding} The row is xquery31:Behavior-reject-inscope-ns.
- `3.10` EventBText rejects it: not Event-B text at '⌢' in result ≔ left ⌢ right The row is xquery31:Behavior-reject-string-concat. EventBText rejects it: not Event-B text at '-' in result ≔ string-join(parts) The row is xquery31:Behavior-reject-string-join.
- `3.11.1.1` The clause is addressed by xpath31:MapConstructor, xdm:MapItem. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-11.
- `3.11.1.2` Lookup written as a function call is xpath31:FunctionCall. The map is xdm:MapItem. Neither class is redeclared. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `3.11.2.1` The clause is addressed by xpath31:ArrayConstructor, xdm:ArrayItem. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-12.
- `3.11.2.2` Lookup written as a function call is xpath31:FunctionCall. The array is xdm:ArrayItem. Neither class is redeclared. The behavioral transition of that imported class, where the owning repository has one, is that machine and is not restated.
- `3.11.3.1` The clause is addressed by xpath31:LookupExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-13.
- `3.11.3.2` The clause is addressed by xpath31:LookupExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-13.
- `3.12.1` event: https://hiltonroscoe.com/ns/gufo/xquery#FlworExpression; carrier: none; class: Shape; claim: order of FLWOR clauses. The clauses co-exist as parts of one expression, so the list is not a phase. Each stage that replaces the tuple stream is a rejected formula in eventb/behavior-coverage.ttl.
- `3.12.2` EventBText rejects it: not Event-B text at '∀' in ∀item·item∈seq⇒bound(item) The row is xquery31:Behavior-reject-for-each. EventBText rejects it: not Event-B text at '⌢' in stream ≔ left ⌢ right The row is xquery31:Behavior-reject-for-stream. EventBText rejects it: not Event-B text at '0' in length=0 The row is xquery31:Behavior-reject-for-empty. In unordered mode the order of tuples from a for clause is implementation-dependent, so that passage names no single order. Ordered mode preserving the binding order is the rejected stream formula. The row is xquery31:Behavior-unresolved-for-order.
- `3.12.3` EventBText rejects it: not Event-B text at '⌢' in stream ≔ left ⌢ right The row is xquery31:Behavior-reject-let-stream.
- `3.12.4.1` event: https://hiltonroscoe.com/ns/gufo/xquery#TumblingWindow; carrier: none; class: Classification; claim: disjoint. Successive tumbling windows do not overlap. That property stays a classification of the window. The tuple-stream effect is clause 3.12.4.3.
- `3.12.4.2` event: https://hiltonroscoe.com/ns/gufo/xquery#SlidingWindow; carrier: none; class: Classification; claim: disjoint. Successive sliding windows may overlap. That property stays a classification of the window. The tuple-stream effect is clause 3.12.4.3.
- `3.12.4.3` EventBText rejects it: not Event-B text at '⌢' in stream ≔ left ⌢ right The row is xquery31:Behavior-reject-window-stream.
- `3.12.5` EventBText rejects it: not Event-B text at '|' in kept ≔ {item | truth(item)=TRUE} The row is xquery31:Behavior-reject-where.
- `3.12.6` EventBText rejects it: not Event-B text at '+' in n ≔ n+1 The row is xquery31:Behavior-reject-count.
- `3.12.7` EventBText rejects it: not Event-B text at '∪' in groups ≔ groups ∪ {key} The row is xquery31:Behavior-reject-group.
- `3.12.8` EventBText rejects stream ≔ reorder(stream): has unknown operator reorder The row is xquery31:Behavior-reject-order.
- `3.12.9` EventBText rejects it: not Event-B text at '⌢' in result ≔ left ⌢ right The row is xquery31:Behavior-reject-return.
- `3.13` An ordered expression sets the ordering mode to orderedOrdering. That transition is eventb/ordered-expr/. An unordered expression sets the ordering mode to unorderedOrdering. That transition is eventb/unordered-expr/. When unordered mode is in effect, the order of a node sequence is implementation-dependent, so that passage names no single after-state. The mode assignment itself is eventb/unordered-expr/. The row is xquery31:Behavior-unresolved-unordered. fn:unordered stays with https://hiltonroscoe.com/ns/gufo/xpath-functions#, which is not imported. The ordered and unordered expressions are the machines in this repository. The row is xquery31:Behavior-not-imported-unordered-fn.
- `3.14` The effective boolean value is a procedure of https://hiltonroscoe.com/ns/gufo/xpath-functions#, which is not imported. The row is xquery31:Behavior-not-imported-functions-ebv.
- `3.15` EventBText rejects result ≔ value(effective): has unknown operator value The row is xquery31:Behavior-reject-switch-value. EventBText rejects it: not Event-B text at '>' in length>1 The row is xquery31:Behavior-reject-switch-length. An error in a case before the effective case may be raised and is not required, so the passage names no single after-state. The first matching case stays an order of co-existing clauses. The row is xquery31:Behavior-unresolved-switch-errors. Case comparison by deep-equal is a function of https://hiltonroscoe.com/ns/gufo/xpath-functions#, which is not imported. The row is xquery31:Behavior-not-imported-functions-switch.
- `3.16` The clause is addressed by xpath31:QuantifiedExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-14.
- `3.17` Try/catch is the try-catch development. The catch is enabled only from the caught phase. First-match among catch clauses stays a shape.
- `3.18.1` The clause is addressed by xpath31:InstanceOfExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-15.
- `3.18.2` EventBText rejects it: not Event-B text at '∪' in env ≔ env ∪ {binding} The row is xquery31:Behavior-reject-typeswitch-env. An error before the effective case may be raised and is not required, so the passage names no single after-state. Sequence-type matching stays the XPath 3.1 sentence and is not restated. The row is xquery31:Behavior-unresolved-typeswitch-errors. Sequence-type matching is the XPath 3.1 sentence, including the rejected item-by-item formula in that repository. This repository does not restate it. The row is xquery31:Behavior-not-restated-typeswitch-match.
- `3.18.3` The clause is addressed by xpath31:CastExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-16.
- `3.18.4` The clause is addressed by xpath31:CastableExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-17.
- `3.18.5` Constructor functions stay with https://hiltonroscoe.com/ns/gufo/xpath-functions#, which is not imported. A call stays xpath31:FunctionCall and is not restated. The row is xquery31:Behavior-not-imported-functions-ctors.
- `3.18.6` The clause is addressed by xpath31:TreatExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-18.
- `3.19` The clause is addressed by xpath31:SimpleMapExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-19.
- `3.20` The clause is addressed by xpath31:ArrowExpression. The machine or the recorded rejection stays in that repository. XPath 3.1 main is 7c2b479e04bf8927ba017f2eb94a06944399ba9c. This repository does not restate it. The row is xquery31:Behavior-not-restated-22.
- `3.21` The validate expression yields an xdm:Node or fails. That transition is eventb/validate-expr/. EventBText rejects it: not Event-B text at '1' in length=1 The row is xquery31:Behavior-reject-validate-length. In-scope schema definitions and the type annotations of a validated node are schema classes. https://hiltonroscoe.com/ns/gufo/xsd11-structures# is not imported, and this repository does not add that import. The row is xquery31:Behavior-not-imported-schema.
- `3.22` Recognized pragma namespaces are implementation-defined, so the expression names no single after-state. The row is xquery31:Behavior-unresolved-extension.
- `4.1` A processor may accept or reject a version other than the modeled XQuery 3.1, so the clause names no single after-state. The row is xquery31:Behavior-unresolved-version.
- `4.2` EventBText rejects it: not Event-B text at '∪' in names ≔ names ∪ {qname} The row is xquery31:Behavior-reject-module-names.
- `4.3` The boundary-space declaration selects one BoundarySpacePolicy individual. That transition is eventb/boundary-space/. EventBText rejects it: not Event-B text at '>' in card(decls)>1 The row is xquery31:Behavior-reject-boundary-card.
- `4.4` EventBText rejects it: not Event-B text at '>' in card(decls)>1 The row is xquery31:Behavior-reject-collation-card. EventBText rejects collation ≔ resolve(literal): has unknown operator resolve The row is xquery31:Behavior-reject-collation-resolve.
- `4.5` EventBText rejects it: not Event-B text at '>' in card(decls)>1 The row is xquery31:Behavior-reject-base-card. EventBText rejects base ≔ resolve(literal): has unknown operator resolve The row is xquery31:Behavior-reject-base-resolve. A relative or absent base URI may differ between analysis and evaluation, and the default is implementation-defined, so the clause names no single after-state. The row is xquery31:Behavior-reject-base-unresolved.
- `4.6` The construction declaration selects one ConstructionMode individual. That transition is eventb/construction-mode/. EventBText rejects it: not Event-B text at '>' in card(decls)>1 The row is xquery31:Behavior-reject-construction-card.
- `4.7` The ordering-mode declaration selects one OrderingMode individual. That transition is eventb/ordering-declaration/. EventBText rejects it: not Event-B text at '>' in card(decls)>1 The row is xquery31:Behavior-reject-ordering-card.
- `4.8` The empty-order declaration selects one EmptyOrderMode individual. That transition is eventb/empty-order/. EventBText rejects it: not Event-B text at '>' in card(decls)>1 The row is xquery31:Behavior-reject-empty-card.
- `4.9` The copy-namespaces declaration selects one CopyNamespacesMode individual. That transition is eventb/copy-namespaces/. EventBText rejects it: not Event-B text at '>' in card(decls)>1 The row is xquery31:Behavior-reject-copy-card.
- `4.10` EventBText rejects decimal ≔ picture(literal): has unknown operator picture The row is xquery31:Behavior-reject-decimal. EventBText rejects it: not Event-B text at '>' in card(decls)>1 The row is xquery31:Behavior-reject-decimal-card.
- `4.11` In-scope schema definitions and the type annotations of a validated node are schema classes. https://hiltonroscoe.com/ns/gufo/xsd11-structures# is not imported, and this repository does not add that import. The row is xquery31:Behavior-not-imported-schema.
- `4.12.1` EventBText rejects it: not Event-B text at '>' in card(decls)>1 The row is xquery31:Behavior-reject-import-card. The set of library modules available at a target namespace is implementation-defined, so the import names no single after-state. The row is xquery31:Behavior-unresolved-modules.
- `4.12.2` Several library modules may share one target namespace. A cardinality restriction that allowed only one module would forbid the case the recommendation allows. The classification stays in eventb/obligations-coverage.ttl.
- `4.12.3` A location hint is implementation-dependent, so the hint names no single module. The row is xquery31:Behavior-unresolved-location.
- `4.12.4` EventBText rejects it: not Event-B text at '∪' in imported ≔ imported ∪ {module} The row is xquery31:Behavior-reject-import-once.
- `4.13` EventBText rejects it: not Event-B text at '∪' in names ≔ names ∪ {qname} The row is xquery31:Behavior-reject-prefix-names.
- `4.14` A default element namespace declaration sets that component to the declared URI. That transition is eventb/element-namespace/. A zero-length default element namespace declaration makes that component absent. That transition is eventb/element-namespace-absent/. A default function namespace declaration sets that component to the declared URI. That transition is eventb/function-namespace/. A zero-length default function namespace declaration makes that component absent. That transition is eventb/function-namespace-absent/. EventBText rejects it: not Event-B text at '>' in card(decls)>1 The row is xquery31:Behavior-reject-namespace-card. EventBText rejects it: not Event-B text at '¬' in ¬(uri=xmlNs) The row is xquery31:Behavior-reject-namespace-xml.
- `4.15` The language module says 'A keyword and an optional sequence of literals attached to a variable declaration or a function declaration.'. The classification stays in eventb/obligations-coverage.ttl.
- `4.16` EventBText rejects it: not Event-B text at '∪' in env ≔ env ∪ {binding} The row is xquery31:Behavior-reject-variable-env.
- `4.17` EventBText rejects it: not Event-B text at '>' in card(decls)>1 The row is xquery31:Behavior-reject-context-card. EventBText rejects focus ≔ value(expr): has unknown operator value The row is xquery31:Behavior-reject-context-value.
- `4.18` An external function implementation is implementation-defined, so the declaration names no single function body. The row is xquery31:Behavior-unresolved-external-fn.
- `4.19` The language module says 'A prolog declaration that passes a named option to the processor. The option is not a serialization parameter class.'. The classification stays in eventb/obligations-coverage.ttl.
- `5.1` Minimal conformance is a conformance class. It has no behavioral transition of its own.
- `5.2.1` The Schema Aware Feature disables successful analysis when the encounter is schemaMissing. That guard is the query-processing feature refinement.
- `5.2.2` The Typed Data Feature is an intrinsic mode of one processor. Element and attribute types stay in the XDM ontology.
- `5.2.3` The Static Typing Feature stays a mode. Subtype judgements stay the formal-semantics citation and are not axiomatized. The XPath static-analysis machine is not restated.
- `5.2.4` The Module Feature disables successful analysis when the encounter is moduleMissing. That guard is the query-processing feature refinement.
- `5.2.5` The Serialization Feature does not import the serialization ontology. The recorded row is xquery31:Behavior-not-imported-serialization.
- `5.2.6` The Higher-Order Function Feature disables successful analysis when the encounter is higherOrderMissing. That guard is the query-processing feature refinement.
- `5.3` The language module says 'A processor that analyzes a query and runs it. It also analyzes and evaluates the XPath 3.1 expressions the query embeds.'. The classification stays in eventb/obligations-coverage.ttl.
- `5.4` An implementation-defined syntactic extension is not another XQuery language. The extension expression is xquery31:ExtensionExpression. A vendor grammar is not an OWL production. The classification stays in eventb/obligations-coverage.ttl.
- `A.1.1` The EBNF notation is a grammar metalanguage. OWL 2 DL does not encode production rules. Expression classes name the constructs. A production is not a second class. The classification stays in eventb/obligations-coverage.ttl.
- `A.1.2` Extra-grammatical constraints are side conditions on the grammar, such as occurrence limits that are not a taxonomic split. The classification stays in eventb/obligations-coverage.ttl.
- `A.1.3` Grammar notes explain terminals. They are not a second expression class. The classification stays in eventb/obligations-coverage.ttl.
- `A.2.1` Terminal symbols are a lexer. Character classes depend on the implementation-defined XML edition, which is not imported, and on ISO/IEC 10646, which has no local text. The classification stays in eventb/obligations-coverage.ttl.
- `A.2.2` Terminal delimitation is a lexer rule. OWL 2 DL does not state the longest-match rule. The classification stays in eventb/obligations-coverage.ttl.
- `A.2.3.1` End-of-line handling follows an implementation-defined XML edition, so the clause names no single after-state. The row is xquery31:Behavior-unresolved-xml-edition.
- `A.2.3.2` End-of-line handling follows an implementation-defined XML edition, so the clause names no single after-state. The row is xquery31:Behavior-unresolved-xml-edition.
- `A.2.4.1` event: https://hiltonroscoe.com/ns/gufo/xquery#BoundarySpacePolicy; carrier: https://hiltonroscoe.com/ns/gufo/xquery#BoundarySpacePolicy; class: Classification; claim: enumeration. The grammar names the two boundary-space policies. The declaration that sets one of them is eventb/boundary-space/.
- `A.2.4.2` Explicit whitespace handling is a lexical exception inside a direct constructor. OWL 2 DL does not state the character rule. The classification stays in eventb/obligations-coverage.ttl.
- `A.3` Reserved function names are a finite list of strings. A class enumeration would not state the reservation. The classification stays in eventb/obligations-coverage.ttl.
- `B.1` Type promotion and operator tables stay with https://hiltonroscoe.com/ns/gufo/xpath-functions#, which is not imported. The row is xquery31:Behavior-not-imported-functions-ops.
- `B.2` Type promotion and operator tables stay with https://hiltonroscoe.com/ns/gufo/xpath-functions#, which is not imported. The row is xquery31:Behavior-not-imported-functions-ops.
- `C.1` event: none; carrier: https://hiltonroscoe.com/ns/gufo/xquery#XQueryStaticContext; class: Classification; claim: functional. The appendix lists static-context components as functional properties and closed enumerations. The declarations that set them are the developments under eventb/.
- `C.2` The language module says 'The dynamic context of an XQuery evaluation. It refers to one XQuery static context and one focus, and it carries the documents, collections, date, and timezone available while a query runs.'. The appendix repeats the dynamic-context components. They are functional links of the context individual.
- `D` Each implementation-defined item in the appendix is a choice the recommendation does not decide. The row is xquery31:Behavior-unresolved-appendix-d.
- `E.1` Normative references are citation records in ontology/references.ttl. That module is not in the reasoned graph. A bibliographic entry is not a domain class. XML, Namespaces, and XPath 1.0 are not imported. The classification stays in eventb/obligations-coverage.ttl.
- `E.2` The XQuery 1.0 and XPath 2.0 Formal Semantics recommendation is a non-normative citation. Its inference rules are not axiomatized. XQueryX is the alignment in ontology/alignment.ttl and is not a second language. The classification stays in eventb/obligations-coverage.ttl.
- `E.3` Background material names earlier papers. It does not add a class of the language. The classification stays in eventb/obligations-coverage.ttl.
- `F` The error appendix is a registry of codes. One class per code would not state the condition. The classification stays in eventb/obligations-coverage.ttl.
- `G` application/xquery is an IANA media-type name. The name is not a second XQuery language. The classification stays in eventb/obligations-coverage.ttl.
