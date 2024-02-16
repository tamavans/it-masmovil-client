/*
 * B2B Partner Swagger
 * # Notas de Release  * **1.1.0 (13/10/2021)**   - Endpoint modificados:      /v1/query-util/disconnect-motive:     Se añade la información de los Submotivos dentro de cada motivo.          /v1/accounts/{id}/consumption-limit:     Corrección de códigos de retorno           /v2/login-api:     Mejoras de seguridad          /api/v1/assets:     Se puede filtrar por número de teléfono aunque la fecha de activación sea mayor a 6 meses          /api/v2/assets:     Se puede filtrar por número de teléfono aunque la fecha de activación sea mayor a 6 meses          /v1/accounts/port-out:     Se añade información de los estados sobre filtro de estado de la petición.        - Endpoints actualizados:      /api/v2/assets/_*_/disconnect:     Se añade la selección del Submotivo para solicitar la baja de la línea.      /api/v2/assets/_*_/history:     Se modifica la respuesta con los nuevos campos solicitados                * **1.0.0 (08/04/2021)**   - Actualizada la versión del swagger a [openapi 3.0.0](https://app.swaggerhub.com/help/tutorials/openapi-3-tutorial).      - Actualizada Autorización de endpoints, afecta al swagger:     - Elección de servidor o entorno.     - Autorización de endpoints en el swagger, ver botón Authorize. Información apiKey, permitirá autorizar todos los endpoint del swagger en un solo paso:       - `Bearer <sessionId>`.          - **Actualizado Content-type de todos los endpoint generando nueva versión:**     - Actualizado `content-type: application/octestream` a `content-type: application/json`        - Endpoint añadidos:     - /v1/cases/{id}/comments      - /v1/cases/{id}/attachments     - v1/cases/{id}/history     - /v1/cases/{id} PATCH      - Endpoint modificados:     - /v1/assets/{id}/history:          - Eliminados los campos idAdjunto y urlAdjunto.     - /v2/order-items/{id}:         - Añadidos los campos motivoCancelacion y subMotivoCancelacion.         - Nuevo campo en la respuesta retryParameters con el valor de los parámetros  configurables en los reintentos.         - Añadidos los campos noRetorno y fechaPortabilidad.     - /v1/order-items:         - Nuevo campo en la respuesta retryParameters con el valor de los parámetros  configurables en los reintentos.         - Añadidos los campos noRetorno y fechaPortabilidad.     - /v1/order-items/{id}/retry:         - Modificación para que reciba como un array con los parámetros que se quieren reintentar. Los parámetros serán los mismos que los devueltos para la orden.     - /v2/assets/{id}/change-sim:         - Se añade document como campo requerido para solicitud de sim     - /v2/assets:         - Se modifican los valores posibles para filtrar por el parámetro Status     - /v1/assets/{id}/barrings:         - Se modifica el tratamiento de la respuesta para los parámetros outboundSMSs y inboundSMSs.     - /v1/accounts/{id}/order-items:         - Añadidos los campos noRetorno y fechaPortabilidad.     - /v1/cases/{id}:         - Se añade la información de los comentarios, los adjuntos y el histórico relacionados al caso.     - /v1/accounts/{id}/cases         - Se añade la información de los comentarios, los adjuntos y el histórico relacionados al caso.     - /v1/cases         - Se añade la información de los comentarios, los adjuntos y el histórico relacionados al caso.     - /v1/accounts/{id}/order-items         - Se añade información relativa a Bono_Datos,Bono_SMS,Bono_Voz, Id_Tarificador y sus promociones y bonos adicionales relacionados, productId, ProductRelation     - /v1/order-items         - Se añade información relativa a Bono_Datos,Bono_SMS,Bono_Voz, Id_Tarificador y sus promociones y bonos adicionales relacionados, productId, ProductRelation     - /v2/order-items/id         - Se añade información relativa a Bono_Datos,Bono_SMS,Bono_Voz, Id_Tarificador y sus promociones y bonos adicionales relacionados, productId, ProductRelation.     - /v1/accounts/{id}/asset         - Se añade información relativa a Bono_Datos,Bono_SMS,Bono_Voz, Id_Tarificador y sus promociones y bonos adicionales relacionados,fecha portabilidad y fecha de última modificacion.      - /v2/asset         - Se añade información de fecha portabilidad y fecha de última modificación.     - /v2/asset/{id}         - Se añade información de fecha portabilidad y fecha de última modificación.     - /v2/login-api         - Endpoint actualizado a la versión 2     - /v1/order-items             - Nuevo campo en la respuesta transationId     - /v2/order-items/{id}            - Nuevo campo en la respuesta transationId     - /v1/accounts/{id}/order-items           - Nuevo campo en la respuesta transationId            * **0.1.2 (25/02/2021)**     - Endpoint actualizados:       - /v0/assets/{id}/network-status:         - Se actualiza la respuesta del endpoint, se añade la respuesta correcta          * **0.1.1 (19/01/2021)**     - Endpoint actualizados:       - /v0/cases:         - Se añade billingCode como campo requerido para el alta de Reclamaciones e Incidencias.                  * **0.1.0 (11/12/2020)**   - Añadido apartados de Notas de Release, Compatibilidad, Entornos y Soporte en Información general.      - Añadido link de documentación de Solicitud de Cambio de SIM en el apartado de Información Importante.             - Endpoint añadidos:       - /v0/accounts/fav-code       - /v0/accounts/{id}/consumption-limit       - /v0/accounts/{id}/invoices          - Endpoint actualizados a v1:       - /v1/query-util/catalog        - /v1/assets       - /v1/assets/{id}       - /v1/assets/{id}/change-sim       - /v1/login-api       - /v1/accounts       - /v1/order-items/{id}       - /v1/assets/{id}/consumption       - /v1/query-util/catalog          - Endpoint actualizados:       - /v0/order-items       - /v0/assets/{id}/change-asset       - /v1/assets       - /v1/assets/{id}             - Actualizado error response para los siguientes endpoint:       - /v0/accounts/{id}/order-items       - /v0/assets/{id}/change-asset       - /v0/accounts/port-out          - Añadido schema responses 201, petición realizada correctamente. Endpoint actualizados:       - /v0/order-items/{id}/cancel       - /v0/order-items/{id}/retry       - /v0/assets/{id}/barrings       - /v0/assets/{id}/consumption-profile       - /v0/assets/{id}/call-forwarding                - Añadido Id de Producto en consulta de activos (assets) de un CableOperador así como en consulta de un activo por id de activo.      - Añadido en login, el código de facturación devuelve si está o no marcado como favorito.      - Añadido descripción \"Como probar este endpoint\" en aquellos endpoint que necesitan de condiciones especiales para ser probados.      - Añadidos los posibles valores que puede tomar el campo status de order-items.      - Añadidos campos movil, fax y código externo; añadido filtro por número de documento en la consulta de cuentas.      - Añadido método patch para la modificación de datos de cuenta.      - Añadido método para consulta de Facturas de la cuenta indicada filtrada por mes      - Añadido campo errorDescription con la descripción de estado de la orden y se incluye nuevo array con datos de los atributos de la tarifa Fecha_planificada_de_solicitud_de_portabilidad y Fecha_planificada_de_entrega      - Añadido nuevo filtro \"estado\" en los endpoint de consulta de ordenes y activos de un Caleoperador      - Cambio de la estructura de salida de datos en el endpoint de Consultar consumos      - Añadido campo de entrada ExecuteDate en la solicitud de modificación de un activo      - Añadido campo de salida linkCO con las condiciones legales de los productos en la consulta de catálogo      - Corregido: doble listado información precio en consulta de catálogo      - Añadidos campos en listado de Activo y detalle de Activo , Bono_Datos,Bono_SMS,Bono_Voz, Id_Tarificador y sus promociones y bonos adicionales relacionados       - Corregido: modificado el cuertpo de la petición en la llamada del endpoint /v1/accounts/fav-code     * **0.0.2 (17 Julio 2020)**   - Actualizados links de códigos de Provincia, C. Autonoma, País, Tipo de Documento, Tipo de vía.  * **0.0.1 (19 Mayo 2020)**   - Versión inicial.    ## Releases y Compatibilidad  El API RESTful adopta la siguiente __Semántica de Versiones 2.0.0__ para cada Release, cada nueva  versión del API incrementa el número de versión con el siguiente formato:  ```  {MAJOR}.{MINOR}.{PATCH}  ```   1. `{MAJOR}` introduce cambios de API incompatibles con el `{MAJOR}` anterior y también pone `{MINOR}` a `0`,  2. `{MINOR}` introduce nuevas funcionalidades o información que son compatibles con la version anterior también pone `{PATCH}` a `0`,   3. `{PATCH}` introduce correcciones de errores y se mantiene compatible con la versión anterior.   Las versiones preliminares o borradores, cuando se proporcionan, son inestables y pueden no proporcionar la compatibilidad prevista con la especificación en estado de borrador.  Como nota, la API RESTful de la versión 2.X.X es incompatible con las versiones 1.X.X.  Como norma general, cuando una nueva versión de un endpoint es lanzada, la convivencia con la versión anterior del endpoint será de `tres meses`, posteriormente dejará de ser invocable.  A pesar de la compatibilidad retroactiva en las versiones {MINOR} o {PATCH}, los consumidores de la API son los más indicados para evaluar y determinar que su implementación no interrumpe los requisitos de uso.     # Entornos   El API RESTful esta provisto de entornos de testing y de producción.   La metodología utilizada por los URL de los puntos finales de la API tiene el siguiente formato:   ```  https://{ENV_DOMAIN_NAME}/{CONTEXT}/{VERSION}/{RESOURCE}  ```   * `{ENV_DOMAIN_NAME}` indica los nombres de dominio de la API:   * `mydomain.force.com`, following  * `/{CONTEXT}`, indica el contexto de la llamada API = `/cableOperadores/services/apexrest/api`  * `/{VERSION}` indica el número de versión del endpoint = `/v3`  * `/{RESOURCE}` indica el nombre de recurso de la API.  Cualquier parámetro de consulta adicional se añade según sea necesario.   ## Entornos Disponibles    ### 1. Entorno Sandbox  El entorno de sandbox se utiliza para pruebas despues de desarrollar tomando como referencia el swagger \"mockeado\".  #### Nota:   - Nombre Dominio: `sandbox-domain.force.com`   - El token de autorización de acceso Bearer **es necesario** en la API.   ### 2. Production Environment  El entorno de producción es el entorno real con plena seguridad medidas y datos en vivo.  #### Nota:   - Nombre Dominio: `prod-domain.force.com`   - El token de autorización de acceso Bearer **es necesario** en la API.     # HTTPs Requests habituales   - `POST` - Crear un recurso.   - `PATCH` - Actualizar un recurso.   - `GET` - Recuperar un recurso o lista de recursos.   # Server Responses habituales   [Server Responses](https://developer.mozilla.org/en-US/docs/Web/HTTP/Status)   - 200 `OK` - La petición fue correcta (algunas llamadas API calls pueden retornar  201 en su lugar)   - 201 `Created` - La petición fue correcta y el recurso fue creado   - 202 `Accepted` - Petición aceptada   - 400 `Invalid Request` - La solicitud no pudo entenderse debido a que no era válida formato, entrada inválida o falta de los parámetros requeridos   - 401 `Unauthorized` - La petición requiere autorización, autenticación no proporcionada o ha fallado   - 403 `Forbidden` - El usuario no está activado o no tiene permisos para operación solicitada (algunas llamadas a la API pueden devolver 401 en su lugar)   - 404 `Not Found` - El recurso no existe o no es visible para el usuario   - 405 `Method Not Allowed` - El método solicitado no está soportado para el recurso específico   - 500 `Server Error` - Error inesperado. Contacte con soporte   - 503 `Service Unavailable` - El servicio no está disponible actualmente  - `MUTUAL_AUTHENTICATION_FAILED`- Si se realiza una llamada de inicio de sesión desde la API para un usuario con una contraseña caducada o temporal, las llamadas subsiguientes de la API a los métodos personalizados del servicio web Apex REST no se admiten y dan lugar al error **MUTUAL_AUTHENTICATION_FAILED**. Reinicie la contraseña del usuario y haga login con la contraseña no expirada para poder recuperar un id de sesión correcto     # Información Importante      * [**Códigos de Provincia**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001Vy0S/MOr6_eE4OdJFJxAHYU2LaOT6Fcv3OVp.wO4iw7h9zDo) Esta información se utiliza en la creación de clientes, contactos.   * [**Códigos de Comunidad Autónoma**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001Vy0T/KBzalBWdoM0i7c2VvD8snpASuSTT1lCew_9e1zuGFfQ) Esta información se utiliza en la creación de clientes, contactos.   * [**Códigos de País**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001Vy0L/l9rckA6dXGJm3zcCrnh0hqwZ6AarVcNSNqSF61zkSWw) Esta información se utiliza en la creación de clientes, contactos.   * [**Códigos para Tipo de Documento**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001Vy0Q/SBLUoL7oRvY.9JCBq07k93ROudfy3gAcErE0zNe9fy0) Esta información se utiliza en la creación de clientes, contactos.   * [**Códigos para Tipo de Vía**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001Vy0R/V4QxbHlAkfGfV4nVjUOOaqi3o_ZlEkE5QjCMW5ZU8CQ) Esta información se utiliza en la creación de clientes, contactos.   * [**Solicitud Cambio de SIM**](https://masmovil.my.salesforce.com/sfc/p/58000000JnTE/a/4I000001W5WT/91WG4vHDOj9nvDRIWJlZbOAdgxxvIx5haMpfBc_RB2s) Documento necesario para la solicitud de reemplazo de SIM.  * [**Casos Reclamaciones Facturación**](https://mcusercontent.com/bbae14a9273e409eff9d087a4/files/b8acd858-cd8a-4710-b1b3-ef84313d2c16/CableM%C3%B3vil_Plantilla_reclamaciones_Facturaci%C3%B3n_PROTEGIDO.01.xlsx) Documento necesario para los casos de reclamación facturación. # Soporte    Soporte Cablemovil, contacto: [apicommunity@cablemovil.es](mailto:apicommunity@cablemovil.es) 
 *
 * OpenAPI spec version: 1.1.0
 * 
 *
 * NOTE: This class is auto generated by the swagger code generator program.
 * https://github.com/swagger-api/swagger-codegen.git
 * Do not edit the class manually.
 */

package es.gossan.it.masmovil.client.model;

import java.util.Objects;

import com.google.gson.annotations.SerializedName;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * CaseAttachmentSingle
 */

@javax.annotation.processing.Generated(value = "io.swagger.codegen.v3.generators.java.JavaClientCodegen", date = "2022-09-21T11:43:18.819Z[GMT]")
public class CaseAttachmentSingle {
    @SerializedName("id")
    private String id = null;

    @SerializedName("name")
    private String name = null;

    @SerializedName("title")
    private String title = null;

    @SerializedName("caseId")
    private String caseId = null;

    @SerializedName("versionData")
    private String versionData = null;

    public CaseAttachmentSingle id(String id) {
        this.id = id;
        return this;
    }

    /**
     * Id del Adjunto
     * 
     * @return id
     **/
    @Schema(example = "0693H000000RDeXQAW", description = "Id del Adjunto")
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public CaseAttachmentSingle name(String name) {
        this.name = name;
        return this;
    }

    /**
     * Nombre del adjunto
     * 
     * @return name
     **/
    @Schema(example = "Adjunto Postman.PNG", description = "Nombre del adjunto")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CaseAttachmentSingle title(String title) {
        this.title = title;
        return this;
    }

    /**
     * Titulo del adjunto
     * 
     * @return title
     **/
    @Schema(example = "Adjunto Postman", description = "Titulo del adjunto")
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public CaseAttachmentSingle caseId(String caseId) {
        this.caseId = caseId;
        return this;
    }

    /**
     * Id del caso
     * 
     * @return caseId
     **/
    @Schema(example = "5003H000003DrsxQAC", description = "Id del caso")
    public String getCaseId() {
        return caseId;
    }

    public void setCaseId(String caseId) {
        this.caseId = caseId;
    }

    public CaseAttachmentSingle versionData(String versionData) {
        this.versionData = versionData;
        return this;
    }

    /**
     * Información del adjunto en Base64
     * 
     * @return versionData
     **/
    @Schema(example = "aVZCT1J3MEtHZ29BQUFBTlNVaEVVZ0FBQVF3QUFBQzhDQU1BQUFDNjcyQmdBQUFBZTFCTVZFVUFvZUQvLy84QW5OOEFuOThBbmQ4QW10NjAzdlJldHVhczJ2THMrUDBBb3VDbzJmTDgvLzgyc09YMi9QN3grdjNLNlBmVTdQakY1ZmFCeCt5OTRmVnh3ZXBVdCtlZDAvRFk3dm5rOVB1THpPNDRyZVRuOWZ4NnhPc2pxdU9UME85UXRlWml2T2lIek81d3hleGJ0ZVpwdk9uUTUvZUR4T3ViME85K0RkVVZBQUFRdFVsRVFWUjRuTzJkYTRPaXZBNkFvV2xkNWFhSUtPaUlNbWRuZHY3L0x6eTljUy9JcFNxamJ6N3RPZ3J0UTV1a2FSb004ei9KeFpqMGEyK3pQSVo3TjdFc0swbXVZV0IvcnpTMTZ5a3lIb1ovK0xJSVFoaEtnaEdCL1dXanNYMFBsWkV3dGlFd0RFWlRHQkg4dFhQME52TXhNZ2JHSm0wQlVSREJhTC9WM3RhN3kzQVlTd3QxZ3NoNElPdmczYUhCOTVTaE1Hd0w5MEVoaGdmK0hJeGp2WW8vVnMrQ09BeUdEYjFHUlM0WURqMnY3UGwyc0xjb1B5NG91UVpMLytGNlp3Z01QeG1HZ2dteWRqMHVmSFFSUWxEU1EvVGY5QlAzd1lhcFB3d25KSU5Sc0c2UmE3ZnZzZUdHU2YxYmpDQjhvQ0x1RFdOajRSRW94Rk5ldEY3Vk8xQjEzTVVZSHFtSSs4STRqaG9Xc2tNa1ZGOTBIZUFlRTQ4cWt1TmFXNGU3cEI4TVo0OUdvMkNDVDRxcDRuMml2b01ObytNanRHa3ZHS3RrN0JUSkJJeW9mbEViaGx3VUcwdjluYTlMSHhoUnQ3dlpqd2F1S3NMNE5OQXlBYnArM0FkQklUMWdiSHE3V2QyZEthdFJlN2lScGxldzc0WkJ5RzBZbXhIdFZncktCN28zVWdXaHIvdHFqcHN3ZE15UnJDOXliRVRXMkV2aTVLNVQ1UmFNRDMwczZEam5EdVZ1d2xBRDhKOEhZejM2SWFxN0V0TlZMNWwwQ1hSSGovUUdqS3RPRnJRcnlVUVc5NlhSRGVNOHpkZFNkT1UwbVc3ZFNEOEt4azQzQytaOVRiOEViamh3RDRDeDBxZzhkUXJBbld4S0Y0ejlQRmx3MWZOb0dIZVlKTG9FcHcrRzRXaTFxcHFsNlprN0g5SGljQXpUZEw5UHcrTmgrUjBQWC9hM3d6ak9kMkRVMUlZVDJXZlhBb1F3TG5hekVJSWsvZkVIeFlWYVlheG1QQzZvd0ZXMk03YXZCdC9XVTN5SGhRMnZoLzYycHhYR2VXb0k0ODdDbDMwcis0UzZ3NFlzVHBaYzRta3dWak5uUVIrNzU2ZDlvb1k4cnV3dSs2eDMyMkFjNXc3RGdINDdlL0xMMkxyY1ZxZ3RNR1p0U3FRTWpKUmh1QmxXYm9HeG1QM0FHQzV3YzMrdkJZWTcvNEV4UWdBbm5ZczhOWXg0emo3R0ZBRVVkbmdlYWhnL0x6aExwR0NyZlhDb1lVeVBPc3hYQUFXRFlIeTg3c0JnZ3R3V3M2S0U4WXEycEN4Z3FWMTBKWXp3aFdjSkY4REtyQkVsak9UVllWREZvWEk1VkRCbXZtRFZJeW9hS2hqK3Ezb1pGU0ZOR2lvWTlsdkFNRWdqV3FhQ2NYeUhhVUlGMWJXb0NrYjZKakFBKzdkaHZPWXFUU0Znckc3Q2VIM0xtZ200TjJIbzJBUDhKWUxPTjJCNHZ5REtwVTNJdGh2R2J3ajVhUk93dkc0WWJ6Uk5EQU9IblRETWR4b1pkS0pzL29PUlMybEwvNzFOSzVkaXlmYldUcGNRQUs4RHhteVRWTzRrK05nQjQ5K2J3VEN5b2FHQ2NYanhFR2hEOEtVZHh1N2RZSURSRHVObDk5TmFCUzliWWJ5VlA4NUZybDZWMGZFM3M2MVVTTndLNC9KdVNrTmFWeVdNelZTbHdVN29UanV6QS96dzg4U0xETGlkMVFyRG03aHVoV1N4WEM2bTdNdGhPTy9pT0k2Mmx3ZlJJRkViaktrK0tQeGhGNW1RWVl6T21ZZjhxRDBjN21xb1lVemNlUll3RnFQN1Vjci9mZFMyTDdjbmFoaHJIU05qTkF4Y0pGQjREN05yeEd2TjZacTJkVElOaGxCbXBoLyt2UWJCdzJDdzgzTXRNS2JaazJrd01KOGtXOEtUd0tjMFk5aGRMKzFKc1pNU21hYkJRQjZmSHc5Mi9GZ3l1aHFHTTIyN2RSSU1rU0svZkxqZkIyMU9sOVhhRCtYUWhkcUlIZ0NqZVQzaEROYVVWdThaQS9XMjlCYXlVc0lJMm1wbEFBWXJTUklvNTY5VFR4RXM5N3AzTGNqUHpEZGhBRDhLVW5jbzZTL281YXpTNS9TZmhPK05BNklPS0pSdlc3bytGZTZmaXRvcmhaOUtmNVRzejhkd241Uyt5d3VLOGZ0M3cwQytBc2I2MVBKRUFlMjNJazB1WHFUeVpvRGRReVJ6NTFZN0Y2bGhjSDl5N2EzanhiNk1FWjFGalNFbnRsM3hPZjYwN1FPN25MT2pzdVduYWdHbE83NC83RzNDdkVOZzA3OHZFTnJ2NGxVY0xjWHhXNXdzczQxazlsMTVrNnNkZlhoZXZBbHVsS2hBaXlhTXFNMFZCNnRjRFdqTno2UEF2bnFTWXlGYVc0VUI2RmpzV2tXbnJFbHdLcDlCakhoL1NMVXRiSzRndDNTTGRacGRrejhBbExXSXFiaGFFWVdJZnhOZmk3dytyL3VVTGpVbmRSaXROUkhxMi9mY044VDFVeTNDZTY3QXFPY1o3Z1dOMmdZNDM2Q0FVL1VqQ3d4OHJuNTBFQWVtZ1RYR2lVdGZCS1BhbGpPSFcwMVZXbmJSZ0tBT1k5dTZUR3ljdW1ZUklQaXNmU2pPcVpSaGdGV3ZNQ1BHTk5RK2pta3ZvZHJ6RldYeFZiL0JKMnIrbW5sRk9CdG5IMzdNSmg4YjRIbWlVbmJ5cG9zR2ZOVmdiRnJMRE1rSGVVZ000eFRhSzdrTUEycVB2TVg1YWhtR2UrRjNYTmRoU0lpWGhCQkxoT1I1L2pGd2w5czVXNGJsbm5lZW9BaFhxakw0T0xvY2o4ZExDcENJYnRndXZlMlBhQ09QUEJVd290MHVvdE5KbHFOWWgwQVF2VlBJWEZjUTI2aWJLeUZZenVlT0ZTZzE2UlVZZm52NEFQTUJkeFJ1SVNKN1gxd1cvNFJFSGhsRWhwYzk5eElNU1BtVnIrektWTnZ5LzdBSkpxYjdGY3V6aG1ITVE0MVU2Zk90VDQvWGNjdTdlRVg4Qm9LTVQwb3dOZ25CekxiSlp4Vm5lcDNyTHFGWWJDTFVNRTlaaXRxSEJpUVZHRjIxTWtSS2JlNlg1bVh0U3VZTzhRZlBuM0FCQS9FSG5SMExSVHdtdjJVMmtZMXFKNitZVUpUSll3dW1MQ1F0VnlrWCtXdTVZYzRhSVdIc3NwRXNNMzRyd1ZzeCtMTG90dHhTYmZlczZjMUtNSnl1UFZieEpOTTI2OFRoOC9sdFYyQ0lKdVMrTlZqczRYb282MDB6OGl6Nkx6Y3JoQTRwNHRPWS80aHQ2MGdZeFYvTTdDK0ZFRDRXZ3V3emtaWnk3cGduWlJpZHRUSkV3UnduSlkzUnd3L1VXZ2dqd20wQlN5SXR3VGpMQnlpRkI1U1k0VUI4RHNlTmFvRmlXc2xlaWVlOXpZZTJhSVNmczh6L0lpZGo1V25LWVpWa3R4WUR0ME9Gb2hLTVE2Y1ZCcW5XbzhDb1ZPSURiUDM0Zkc1NmNkU0VJU2I5NGVSS0VjZWkvb0RVUWJ6UWF1VmdxbkRHcGNkRStJV0xrMEJDSTNyNXlQak0vaUsyeE5hVk9pV2lFYXY4MXU3L3FtU2JYU3hnUkRjcW5xRGNXNGdPeGZOczF1MnJ3VkNXeUtGOUZSTkc4QWhLenJOSVZCV1BXSDZuV0taSU5jazhFZzdqSy90TE1XUktmVHMzN210MmFkQ3l6cmkxWm9la2RHSmw0Mllhcm5HTXBRcURLQ3Mrc2dlZm45L21YODJyS1BKNUpPTmJFa1poRGdzbFdJTWg1dE4zcGFOWWVWU3hBMFpoVFc3bml3T1VzNHQ1NlJ3d3NzZnJyTmVsQzVWZ0tNLzg4RTVBVWg0MVFXWnYySDl5WThJdlgrZ3k2YUgreldEa20xMmk4a3dmR08zVGhBNDdDY1Bwc2VvRmNsb1dpNHdkcFlIRkhJbENpMUFSV2t3Rlkyc3ZLeUpuQVNrWFhaYWVwVnRxY1hPYTFFWkdEa09vSmw4QjQ2TjI2L1lBYytHQmZ2YUtwVkJ2NjdyTW5qV2IrUHdmQzJsaHhNQlg2WXlBb0lvVTNrcXBLRGNuSkZSa1ppSXhaMTlZUXptMWt1Ykk0QjJQcXdxVXV4bFJ5NjBWbmN2V0pxdmU5YUlZRHpGZElpUU5XbTdmRkRERVpPNndaNEJKS2p4bDVxRElYbVdQaitUMlNYNVorQjI1TmNsaFNHVlo5Ym00L2V0L2tJamVXc0FJaGdUWmdBZ0lCSTZDZmZhNUNnYi9TbmVPQTRqMUZCL2t3cmZML0FWaEpJcGZpOW13UVUwWVl2NVVxaG5jZERsclF2VU9oK0gwQ05DVjYwcUxKNGFFZGUrRUlWV2VZbjFVRHJVUU1kSU1xV09jdkk5cHBUOHlFKzBJRFJoeUY3MnErVVFyRjMwSFBYVURPWXh1ZjBzMFpMODE4dWJ6MnpoRURzN2MxMWJBa0VwalhSUWdsZ0ZLL0drWEsyUU9nOWtDNFRVV1EwSDBmaXY3STFma2lRS0dVQkJzNm1aM3lUOHIxWUh1dEJKSUJvUjdKS2ZRbGJoemxHOXBRSzRZMW5JZ2Jna3FmVnlESVhXZVJ4ZTNYSWgxNGNNRXJjeFZLbjlJZUt2NWt1TXYrMWVSUmlYTm84MVd4cGlJQ0lDNGJBMUdac1BYSWFZYWs2QTkwN3BJT0RrMkVMR2pqOEtPWEF0bXh3eXoxNDZSZUdUTzRud3lqRVEwS29ETXYvVHM4SG9OZzRPdmdKRlhBVjN2THBmTFlSZUxOYmhndExhL1dIeGttVThHRVN3cXJiZmtnbXgxT0o5bHJSaHg1cUVCb3dpY3hadm9RNHlmM0svYjJQVGVDOS9zeXZkbDQ0akI2RmpKNVYvTlVpVnpXZVZyMHFyVVlSaW9VVWlkcmRNYWgyeDVzRWg4L0ZYcTQ2bit2WDBwVGxiT01FTDErQ0FsV284WmRoV01ZWGFQd2VneFM2clJZRE5iNytOOUE4YXlEZ05RdlJReUhhemcxcUtuUWsva2k5cml4bTYxeEVNV1FXM0FvRzJwbE5YaGUrY29yWlhhK1dpZEJHeWVHWjNSbjFLanlMV01ZeU1CUWxKNXhFNWtuL0pJVjU2Zmdkd0tTWjhIdzBoWWpoTXZoZWJqenJoVGVUWlFMaXU5eTU2YkNHSlZndzRBaDhMNWQ3YnkxM1laeDZwMXA1QVBjcU4zRGl3Z0sxaXdMWWlWZnloS1E5TUZaM2pZZmtmZjM0dkxWNEt5NVQycm8xWThZUGJUcFIvRmNmUnRoNGI4TFpEa3VJdFduaGQvWDZTeEVaT2k1cFh3Ky9weDdPK0NvdVFRcFAvKy9UdGJ0UlppNGdhSHhXSnhDTnlzcERrZ2xCNisyYTM5eGRIdENHc2VCWXplNlFmQWk2UlJ2VndwTjgxMnE3aW5pNnN2WGdDby9SU3g3MVcvaEt2WEU3YTZzUzBwN2x0OXdVekxKcUtvM1ZiZFBXTWY4U1oyV1ZadUN5aU0zZzdyM1VVNDd6MzB1WGJKRXR6aWlYVnNOUW9QQmovbDdFK1cramc1ejFHYmlDWHJVNUsxczZUWVdad2hFRnNiZWZENzRiY1g3b3hoUGk1dHFxTXhWMEpJSW16dFUyWkpsa2ovOVh3WVZIMTVXUzNUSG90Ry9mZlBqMWpNSUd1KzVPejd6NWkwNkNlRE1ZT3ppaWd1V0R6RHJoYkhzbVlBQThzcEVnV1BTcHl2Q0pLbnN1WUJ3OEJKK2kvY0R5bndxVkVBbkZuQmFPUUxQbEp3bnY0MEV4aFBsTXJ4N3hsWWs2Y0s4VXN3WnVCblBGUEswVERqS1l2RStVZ3BHNERCZUwvVGVXVWg1ZDF2WThLQm9SY1FWQWwwRy8xQ29DOHFVQTFvRzZXVXU3ZVRTdlVoRHVOOUhRMys4cTRhakRrRU5KNGlqZTB0NHcwclJFaHA3dW9aOVl6QnR4SFNmTDh3aS9HOG8wTmVmVWxvQ2NhYlZJWXRpN3E4TklQUlA2UHJWUVFNWmJJdUQ0VytYUzJxUlAxMmRnNmpJNkg2RmFYMUhiZ2lTUDVPZnBlNi9ub0p4dVBQRno5TmNOTCtLakc1ZmZJdTlaY2dqNFIzd0hpUGRUeWdhK2NiNXJKVEJXL2dlQUd5Rkk2V0NzYkxSelVvaXB1dmxjOFAzd1F2VFFOSTB1TWRlOFVadGRjMXI0QWdiU1NqZHNONHpZbkMwdStLTXpLOVlVeCtTZmt6cGFYRUNVSkp1RkM3M2pkZ21PR3ZIUnVRWGkyZVJwbTl1NWFmdGIyZWw4UGVqRjA1QzMvOXBZNG8yeTUxVnY3Q1pxODFUc056OEdNdi9kV2dsL2cyWVhpLzlHVnlwSmQ2SEFqamw5Sm9IaDdRQW9QUytIMHpSUjU2MXcvRGRLNi9Ub3ZpL20rMEhnamo5OWtVUlpSYkh3elRmazVxMVVoQmpUTlNXbUdZVWZKN0JrZjlOSloyR0tiem5CVEVFVkorVmN1ZFlKaW0zM0ZvWjBhQ3RMSm9MWUZwTGs3eng2RlRYM1RDTU0zdHpFY0g0UHF4eUR2Q29KTWxoWnZGRXA4bVlDbDN4ZTRHd3pUWGk5UkNUU0RQSndRb0hiNFFtd2lEaXVNZjloWWd0a0lXaTJPTXdIcHkvQmhReHd2Tjd3bUR5eXJhMlQ4L0FWMGNIK3hkOU5HcnlNUzRidmI1RW9iTDdZRG0vV0EwNUU3RjBlSDJ5UUtxeHM0OXczaERaU3lNVzJXOVJncUpveFM2ZUFBMmd2NXh2SUV5Rm9iWldmeHVyUEM4ekxYdFl1WHBaS3F4NExyUXJ6ZHpHUTFqZTQraGtTVXZ4ell6WWxsRVU1Ykp4RW00dU5QOGtESWF4ajAySkN0VjNlTEZKWFFUaTh2cEdoNjJ3NEs3WTJROERGLy8wQ0Qxa3NSTW5Mc1lEcVdNaDZIZm9HaUxaWTZWQ1RBOHplSFNvbExnczJRQ0ROUFdPMUhJUFp6S1FUSUZodDRzUVp4cTZ0SjRtUVJENTNzM1ZKV2RIaTJUWUpnYmZSTUYzZDl5M3BScE1MSnErZE9GcU5LWEh5MFRZWmloSHBOQ1duTXpIeWxUWVdSVnhLWUpDbTdmNkFFeUdZWU9HcHFEM0tObE9neHpQelhRbzNVamFJcG9nR0dtMDJpUXViRFFBc01NSnRnVUlEZlRNeDhtV21DWXk5YjNvdHhrQWRvRC91TkZEd3d6c3NhcFVlemVOMXd6VERUQk1KMXd4T0FBb25sL2NLTG9nbUdhMi9ZMzBiV2dRSzYybkJzOW9nOEdlMFBOa01HQkRIMHBONXBFSnd4ekhaS2VxZ093K3IwS3p4V3RNRXh6RmVBZXd3T1FkYmxqeEgrMGFJWmhtdDRoYWI0cXFFb2llOXZCN0VRN0RDciswU0xxOGNIZU91YmFjN0ttRmJrSERKUHZBckU2OE5WZElFUk93WGFPMHlPVE84RmdFbThQd1IrK0RaU2NybC9CWlRralgxTXRkNFR4KytULzlQN2FablJ4Y0FrQUFBQUFTVVZPUks1Q1lJST0=", description = "Información del adjunto en Base64")
    public String getVersionData() {
        return versionData;
    }

    public void setVersionData(String versionData) {
        this.versionData = versionData;
    }

    @Override
    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CaseAttachmentSingle caseAttachmentSingle = (CaseAttachmentSingle) o;
        return Objects.equals(this.id, caseAttachmentSingle.id) && Objects.equals(this.name, caseAttachmentSingle.name)
                && Objects.equals(this.title, caseAttachmentSingle.title) && Objects.equals(this.caseId, caseAttachmentSingle.caseId)
                && Objects.equals(this.versionData, caseAttachmentSingle.versionData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, title, caseId, versionData);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CaseAttachmentSingle {\n");

        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    caseId: ").append(toIndentedString(caseId)).append("\n");
        sb.append("    versionData: ").append(toIndentedString(versionData)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces (except the first line).
     */
    private String toIndentedString(java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

}
