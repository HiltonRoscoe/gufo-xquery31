# gUFO XQuery 3.1

Namespace `https://hiltonroscoe.com/ns/gufo/xquery#`. Turtle prefix `xquery31`.

The pinned edition is XQuery 3.1: An XML Query Language, W3C Recommendation 21 March 2017, `https://www.w3.org/TR/2017/REC-xquery-31-20170321/`.

This commit is the factory scaffold. The spine imports gUFO, markup, the XDM 3.1 owner, and the XPath 3.1 owner. It declares no domain class.

## Gate

```powershell
.\ci\gate.ps1
```

On this machine, `JAVA_HOME` must point at a JDK 25 and `./mvnw test` is the same gate. Sibling checkouts supply the imports. `ci/upstream.lock` pins those commits. When the siblings are not next to this repository, pass `-Dsibling.root` to the directory that contains them.

`xquery31:specQuote` is declared and unused.
