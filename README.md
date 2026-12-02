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
eventb/query-processing-coverage.ttl  which sentences the pilot formalizes
eventb/query-processing/            Camille text for analysis before evaluation
```

`eventb/` is not imported by the spine or by `ontology/language.ttl`. The gate file list does not load it. The Event-B coverage vocabulary is `https://hiltonroscoe.com/ns/gufo/eventb-coverage#`, artifact `com.hiltonroscoe.gufo:gufo-eventb-coverage`. Registries under `eventb/` import that IRI. This repository does not carry a copy.
