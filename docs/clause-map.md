# XQuery 3.1 clause map

Pin: XQuery 3.1: An XML Query Language, W3C Recommendation 21 March 2017, `https://www.w3.org/TR/2017/REC-xquery-31-20170321/`. The file is `references/REC-xquery-31-20170321.html`.
Namespace: `https://hiltonroscoe.com/ns/gufo/xquery#`. Prefix: `xquery31`.

The spine imports gUFO, markup, `https://hiltonroscoe.com/ns/gufo/xdm#` at `0347265648c9e1944aefffd180132b10e2f08540`, and `https://hiltonroscoe.com/ns/gufo/xpath31#` at `79d121dc5f70b133af6bcdb95d25af9c63d07fcf`. No domain class is declared on the spine. Domain classes are in `ontology/language.ttl`.

## Reference rows

| Document | Cited edition | Modeled edition | Row |
|---|---|---|---|
| XDM 3.1 | XQuery and XPath Data Model 3.1, 21 March 2017 | the same string, owner `https://hiltonroscoe.com/ns/gufo/xdm#` | Import. A sequence is `xdm:Sequence`. A node is `xdm:Node`. This ontology does not redeclare them. |
| XPath 3.1 | XML Path Language (XPath) 3.1, 21 March 2017 | the same string, owner `https://hiltonroscoe.com/ns/gufo/xpath31#` | Import. XQuery 3.1 is an extension of that recommendation. An expression, the focus, and both contexts stay there. Where an XPath axiom is false, the XQuery class is new and `markup:alignsWith` is used. |
| XML 1.0 and XML 1.1 | XML 1.0 no earlier than the Third Edition, edition implementation-defined, or XML 1.1 | XML 1.0 Fifth Edition, 26 November 2008 | T2. Not imported. A query is not a subclass of an element. |
| Namespaces | Namespaces in XML, or Namespaces in XML 1.1; the pair with XML is implementation-defined | Namespaces in XML 1.0 Third Edition, 8 December 2009 | T2. Not imported. A namespace declaration aligns with `xmlns:PrefixBinding` and is not a subclass of it. |
| XPath 1.0 | XPath 1.0, 16 November 1999 | XPath 1.0, 16 November 1999 | The editions match. The result-type and node-set axioms are false. The citation names them. `markup:alignsWith` is in `ontology/alignment.ttl`. Not an import. |
| XQueryX 3.1 | XQueryX 3.1, 21 March 2017 | the element that spells a query | Alignment in `ontology/alignment.ttl`. Not a second language and not a second ontology. |
| Formal Semantics | XQuery 1.0 and XPath 2.0 Formal Semantics, 14 December 2010 | none | Citation. The inference rules are not axiomatized. |
| Functions and Operators 3.1 | 21 March 2017 | owner `https://hiltonroscoe.com/ns/gufo/xpath-functions#` | Not imported. Calls that already exist stay `xpath31:FunctionCall`. Bodies and operator tables are recorded. |
| Serialization 3.1 | 21 March 2017 | owner `https://hiltonroscoe.com/ns/gufo/serialization#` | Not imported. Parameters are recorded. The conformance flag is `xquery31:SerializationFeature`. |
| XML Schema | 28 October 2004, or 5 April 2012, implementation-defined | not this import | Citation. No schema type is declared here. |

## Where the classes live

`xquery31:Query` is the query text. `xquery31:QueryRun` is the event that executes it. The text is not the event.

`xquery31:FunctionDeclaration` defines an `xdm:FunctionItem` and is not that item. `xquery31:Query` and `xquery31:FunctionDeclaration` use `markup:alignsWith` with `xml1:Element`. A direct element constructor does the same. None of them is a subclass of that element.

`xquery31:XQueryStaticContext` is a subclass of `xpath31:StaticContext`. No XPath static-context axiom is false of it. XQuery adds boundary space, construction, ordering, empty order, and copy-namespaces. `xquery31:XQueryDynamicContext` narrows `xpath31:DynamicContext` the same way.

`xquery31:XQuery31Language` is a subclass of `xpath31:HostLanguage`. It is not a subclass of `xpath31:XPath31Language`, because that class is disjoint with a host language. The two languages align.

`xquery31:FlworExpression` is an expression. It is not a subclass of `xpath31:ForExpression` or `xpath31:LetExpression`, because those two are disjoint and one FLWOR may contain both a for clause and a let clause.

`xquery31:QueryRun` is not a subclass of `xpath31:Evaluation`. An evaluation is an event over one expression and does not apply a prolog. The same difference holds for `xquery31:QueryAnalysis` and `xpath31:StaticAnalysis`.

A query body is an `xpath31:Expression`. A node constructor is a primary expression. The node it builds is `xdm:Node`.

Non-normative appendices H, I, J, K, and A.4 are not leaves.
