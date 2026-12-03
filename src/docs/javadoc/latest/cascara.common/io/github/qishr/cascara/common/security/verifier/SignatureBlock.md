Package [io.github.qishr.cascara.common.security.verifier](index.md)

# Class SignatureBlock
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.common.security.verifier.SignatureBlock<br/>
<br/>

----

<span style="font-family: monospace; font-size: 80%;">public class __SignatureBlock__</span>


## Constructor Summary

| Constructor                                                                                                             | Description |
|-------------------------------------------------------------------------------------------------------------------------|-------------|
| SignatureBlock([InputStream](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/InputStream.html) in) |             |



## Method Summary

| Modifier and Type                                                                                          | Method                                                                                                                                                         | Description |
|------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------|
| public [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)            | [getCertificates](#getcertificates)()                                                                                                                          |             |
| public [SignedData](../../../../../../../io/github/qishr/cascara/common/security/cms/SignedData.md)        | [getSignedData](#getsigneddata)()                                                                                                                              |             |
| public static [SignedData](../../../../../../../io/github/qishr/cascara/common/security/cms/SignedData.md) | [signedDataOrNull](#signeddataornull)([ASN1Sequence](../../../../../../../io/github/qishr/cascara/common/security/asn1/types/constructed/ASN1Sequence.md) seq) |             |



## Method Details

### getCertificates

<span style="font-family: monospace; font-size: 80%;">public [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html) __getCertificates__()</span>




---

### getSignedData

<span style="font-family: monospace; font-size: 80%;">public [SignedData](../../../../../../../io/github/qishr/cascara/common/security/cms/SignedData.md) __getSignedData__()</span>




---

### signedDataOrNull

<span style="font-family: monospace; font-size: 80%;">public static [SignedData](../../../../../../../io/github/qishr/cascara/common/security/cms/SignedData.md) __signedDataOrNull__([ASN1Sequence](../../../../../../../io/github/qishr/cascara/common/security/asn1/types/constructed/ASN1Sequence.md) seq)</span>




---

