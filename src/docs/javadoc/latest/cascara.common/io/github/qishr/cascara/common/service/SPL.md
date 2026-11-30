Package [io.github.qishr.cascara.common.service](index.md)

# Interface SPL
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.common.service.SPL<br/>
<br/>
All Implemented Interfaces:<br/>
    [TreeNode](../../../../../../io/github/qishr/cascara/common/util/TreeNode.md)<[SPL](../../../../../../io/github/qishr/cascara/common/service/SPL.md)>


----

<span style="font-family: monospace; font-size: 80%;">public interface __SPL__</span>


## Method Summary

| Modifier and Type                                                                                              | Method                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | Description                                                                                           |
|----------------------------------------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------|
| public static [SPL](../../../../../../io/github/qishr/cascara/common/service/SPL.md)                           | [getRoot](#getroot)()                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | Retrieves the root Service Provider Layer.                                                            |
| public static boolean                                                                                          | [isBooting](#isbooting)()                                                                                                                                                                                                                                                                                                                                                                                                                                                                |                                                                                                       |
| public static @io.github.qishr.cascara.common.annotation.Experimental boolean                                  | [hasBooted](#hasbooted)()                                                                                                                                                                                                                                                                                                                                                                                                                                                                |                                                                                                       |
| public static void                                                                                             | [setSignaturePolicy](#setsignaturepolicy)([SignaturePolicy](../../../../../../io/github/qishr/cascara/common/security/policy/SignaturePolicy.md) policy)                                                                                                                                                                                                                                                                                                                                 |                                                                                                       |
| public static T                                                                                                | [load](#load)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<T> serviceType, [ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md) metadata)                                                                                                                                                                                                                                                        | Returns an instance of a specific service provider.                                                   |
| public static T                                                                                                | [load](#load)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<T> serviceType)                                                                                                                                                                                                                                                                                                                                                                 | Returns an instance of a service provider.                                                            |
| public static T                                                                                                | [load](#load)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<T> serviceType, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) defaultProviderFqcn)                                                                                                                                                                                                                                               | Returns an instance of a service provider.                                                            |
| public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)   | [getName](#getname)()                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |                                                                                                       |
| public abstract [TrackableList](../../../../../../io/github/qishr/cascara/common/trackable/TrackableList.md)   | [getModules](#getmodules)()                                                                                                                                                                                                                                                                                                                                                                                                                                                              |                                                                                                       |
| public abstract [TrackableList](../../../../../../io/github/qishr/cascara/common/trackable/TrackableList.md)   | [getDeclaredProviders](#getdeclaredproviders)()                                                                                                                                                                                                                                                                                                                                                                                                                                          |                                                                                                       |
| public abstract [TrackableList](../../../../../../io/github/qishr/cascara/common/trackable/TrackableList.md)   | [getVisibleProviders](#getvisibleproviders)()                                                                                                                                                                                                                                                                                                                                                                                                                                            |                                                                                                       |
| public abstract boolean                                                                                        | [isPublic](#ispublic)()                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |                                                                                                       |
| public abstract [SPL](../../../../../../io/github/qishr/cascara/common/service/SPL.md)                         | [getParent](#getparent)()                                                                                                                                                                                                                                                                                                                                                                                                                                                                |                                                                                                       |
| public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)       | [getChildren](#getchildren)()                                                                                                                                                                                                                                                                                                                                                                                                                                                            |                                                                                                       |
| public abstract [SPL](../../../../../../io/github/qishr/cascara/common/service/SPL.md)                         | [getChild](#getchild)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)                                                                                                                                                                                                                                                                                                                                                                 |                                                                                                       |
| public abstract boolean                                                                                        | [hasChild](#haschild)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)                                                                                                                                                                                                                                                                                                                                                                 |                                                                                                       |
| public abstract [SPL](../../../../../../io/github/qishr/cascara/common/service/SPL.md)                         | [create](#create)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)                                                                                                                                                                                                                                                                                                                                                                     | Creates a service provider layer with the specified name.                                             |
| public abstract [SPL](../../../../../../io/github/qishr/cascara/common/service/SPL.md)                         | [createPrivate](#createprivate)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)                                                                                                                                                                                                                                                                                                                                                       | Creates private a service provider layer with the specified name.                                     |
| public abstract void                                                                                           | [remove](#remove)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)                                                                                                                                                                                                                                                                                                                                                                     |                                                                                                       |
| public abstract [Set](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/Set.html)         | [findServiceTypes](#findservicetypes)()                                                                                                                                                                                                                                                                                                                                                                                                                                                  | Returns a list of all known service types.                                                            |
| public abstract [Set](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/Set.html)         | [findServices](#findservices)()                                                                                                                                                                                                                                                                                                                                                                                                                                                          | Returns a list of metadata for all known service types.                                               |
| public abstract [ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md) | [findProvider](#findprovider)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType)                                                                                                                                                                                                                                          | Retrieves metadata of the nearest known provider of the specified service type.                       |
| public abstract [ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md) | [findProvider](#findprovider)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType, [Predicate](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/function/Predicate.html)<[ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md)> capabilityPredicate)         | Retrieves metadata of the nearest known provider whose capabilities satisfy the given predicate.      |
| public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)       | [findAllProviders](#findallproviders)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType)                                                                                                                                                                                                                                  | Retrieves metadata of all known providers of the specified service type.                              |
| public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)       | [findAllProviders](#findallproviders)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType, [Predicate](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/function/Predicate.html)<[ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md)> capabilityPredicate) | Retrieves metadata of all known providers whose capabilities satisfy the given predicate.             |
| public abstract [ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md) | [getProvider](#getprovider)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) providerName)                                                                                                                                                                                                                                                                                                                                                   | Retrieves metadata of the specified provider if it exists in this layer, otherwise `null` is returne. |
| public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)       | [getProviders](#getproviders)()                                                                                                                                                                                                                                                                                                                                                                                                                                                          | Retrieves metadata of providers in this layer.                                                        |
| public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)       | [getProviders](#getproviders)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType)                                                                                                                                                                                                                                          | Retrieves metadata of providers of the specified service type in this layer.                          |
| public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)       | [getProviders](#getproviders)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType, [Predicate](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/function/Predicate.html)<[ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md)> capabilityPredicate)         | Retrieves metadata of providers in this layer whose capabilities satisfy the given predicate.         |
| public abstract boolean                                                                                        | [hasProvider](#hasprovider)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)                                                                                                                                                                                                                                                                                                                                                           |                                                                                                       |
| public abstract void                                                                                           | [registerClass](#registerclass)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<?> clazz)                                                                                                                                                                                                                                                                                                                                                     |                                                                                                       |
| public abstract void                                                                                           | [registerJar](#registerjar)([Path](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/nio/file/Path.html) jarPath)                                                                                                                                                                                                                                                                                                                                                        |                                                                                                       |



## Method Details

### getRoot

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.NonNull<br/>
public static [SPL](../../../../../../io/github/qishr/cascara/common/service/SPL.md) __getRoot__()</span>

Retrieves the root Service Provider Layer.


---

### isBooting

<span style="font-family: monospace; font-size: 80%;">public static boolean __isBooting__()</span>




---

### hasBooted

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Experimental<br/>
public static @io.github.qishr.cascara.common.annotation.Experimental boolean __hasBooted__()</span>




---

### setSignaturePolicy

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Experimental<br/>
public static void __setSignaturePolicy__([SignaturePolicy](../../../../../../io/github/qishr/cascara/common/security/policy/SignaturePolicy.md) policy)</span>




---

### load

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.NonNull<br/>
public static T __load__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<T> serviceType, [ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md) metadata)</span>

Returns an instance of a specific service provider.


---

### load

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.NonNull<br/>
public static T __load__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<T> serviceType)</span>

Returns an instance of a service provider.


---

### load

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.NonNull<br/>
public static T __load__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<T> serviceType, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) defaultProviderFqcn)</span>

Returns an instance of a service provider.If there is no provider registered, and the FQCN of a valid provider is supplied,
an attempt will be made to use the supplied provider.


---

### getName

<span style="font-family: monospace; font-size: 80%;">public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __getName__()</span>




---

### getModules

<span style="font-family: monospace; font-size: 80%;">public abstract [TrackableList](../../../../../../io/github/qishr/cascara/common/trackable/TrackableList.md) __getModules__()</span>




---

### getDeclaredProviders

<span style="font-family: monospace; font-size: 80%;">public abstract [TrackableList](../../../../../../io/github/qishr/cascara/common/trackable/TrackableList.md) __getDeclaredProviders__()</span>




---

### getVisibleProviders

<span style="font-family: monospace; font-size: 80%;">public abstract [TrackableList](../../../../../../io/github/qishr/cascara/common/trackable/TrackableList.md) __getVisibleProviders__()</span>




---

### isPublic

<span style="font-family: monospace; font-size: 80%;">public abstract boolean __isPublic__()</span>




---

### getParent

<span style="font-family: monospace; font-size: 80%;">public abstract [SPL](../../../../../../io/github/qishr/cascara/common/service/SPL.md) __getParent__()</span>



**Specified By:**

[TreeNode](../../../../../../io/github/qishr/cascara/common/util/TreeNode.md)


---

### getChildren

<span style="font-family: monospace; font-size: 80%;">public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html) __getChildren__()</span>



**Specified By:**

[TreeNode](../../../../../../io/github/qishr/cascara/common/util/TreeNode.md)


---

### getChild

<span style="font-family: monospace; font-size: 80%;">public abstract [SPL](../../../../../../io/github/qishr/cascara/common/service/SPL.md) __getChild__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>




---

### hasChild

<span style="font-family: monospace; font-size: 80%;">public abstract boolean __hasChild__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>




---

### create

<span style="font-family: monospace; font-size: 80%;">public abstract [SPL](../../../../../../io/github/qishr/cascara/common/service/SPL.md) __create__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>

Creates a service provider layer with the specified name.


---

### createPrivate

<span style="font-family: monospace; font-size: 80%;">public abstract [SPL](../../../../../../io/github/qishr/cascara/common/service/SPL.md) __createPrivate__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>

Creates private a service provider layer with the specified name.Providers in a private layer can only be found by searching the
private layer or its descendants.


---

### remove

<span style="font-family: monospace; font-size: 80%;">public abstract void __remove__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>




---

### findServiceTypes

<span style="font-family: monospace; font-size: 80%;">public abstract [Set](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/Set.html) __findServiceTypes__()</span>

Returns a list of all known service types.


---

### findServices

<span style="font-family: monospace; font-size: 80%;">public abstract [Set](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/Set.html) __findServices__()</span>

Returns a list of metadata for all known service types.


---

### findProvider

<span style="font-family: monospace; font-size: 80%;">public abstract [ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md) __findProvider__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType)</span>

Retrieves metadata of the nearest known provider of the specified service type.


---

### findProvider

<span style="font-family: monospace; font-size: 80%;">public abstract [ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md) __findProvider__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType, [Predicate](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/function/Predicate.html)<[ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md)> capabilityPredicate)</span>

Retrieves metadata of the nearest known provider whose capabilities satisfy the given predicate.


---

### findAllProviders

<span style="font-family: monospace; font-size: 80%;">public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html) __findAllProviders__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType)</span>

Retrieves metadata of all known providers of the specified service type.


---

### findAllProviders

<span style="font-family: monospace; font-size: 80%;">public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html) __findAllProviders__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType, [Predicate](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/function/Predicate.html)<[ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md)> capabilityPredicate)</span>

Retrieves metadata of all known providers whose capabilities satisfy the given predicate.


---

### getProvider

<span style="font-family: monospace; font-size: 80%;">public abstract [ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md) __getProvider__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) providerName)</span>

Retrieves metadata of the specified provider if it exists in this layer, otherwise `null` is returne.


---

### getProviders

<span style="font-family: monospace; font-size: 80%;">public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html) __getProviders__()</span>

Retrieves metadata of providers in this layer.


---

### getProviders

<span style="font-family: monospace; font-size: 80%;">public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html) __getProviders__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType)</span>

Retrieves metadata of providers of the specified service type in this layer.


---

### getProviders

<span style="font-family: monospace; font-size: 80%;">public abstract [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html) __getProviders__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [ServiceProvider](../../../../../../io/github/qishr/cascara/common/service/ServiceProvider.md)> serviceType, [Predicate](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/function/Predicate.html)<[ServiceMetadata](../../../../../../io/github/qishr/cascara/common/service/ServiceMetadata.md)> capabilityPredicate)</span>

Retrieves metadata of providers in this layer whose capabilities satisfy the given predicate.


---

### hasProvider

<span style="font-family: monospace; font-size: 80%;">public abstract boolean __hasProvider__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>




---

### registerClass

<span style="font-family: monospace; font-size: 80%;">public abstract void __registerClass__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<?> clazz)</span>




---

### registerJar

<span style="font-family: monospace; font-size: 80%;">public abstract void __registerJar__([Path](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/nio/file/Path.html) jarPath)</span>




---

