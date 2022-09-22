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

package es.gossan.it.masmovil.client.api;

import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.threeten.bp.LocalDate;

import com.google.gson.reflect.TypeToken;

import es.gossan.it.masmovil.client.ApiCallback;
import es.gossan.it.masmovil.client.ApiClient;
import es.gossan.it.masmovil.client.ApiException;
import es.gossan.it.masmovil.client.ApiResponse;
import es.gossan.it.masmovil.client.Configuration;
import es.gossan.it.masmovil.client.Pair;
import es.gossan.it.masmovil.client.ProgressRequestBody;
import es.gossan.it.masmovil.client.ProgressResponseBody;
import es.gossan.it.masmovil.client.model.CaseAttachmentList;
import es.gossan.it.masmovil.client.model.CaseCommentList;
import es.gossan.it.masmovil.client.model.CaseHistoryList;
import es.gossan.it.masmovil.client.model.CaseListRows;
import es.gossan.it.masmovil.client.model.CasesRequest;
import es.gossan.it.masmovil.client.model.CasesResponse;
import es.gossan.it.masmovil.client.model.NewCaseAttachment;
import es.gossan.it.masmovil.client.model.NewCaseComment;
import es.gossan.it.masmovil.client.model.UpdateCase;

public class CasoApi {
    private ApiClient apiClient;

    public CasoApi() {
        this(Configuration.getDefaultApiClient());
    }

    public CasoApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Build call for addCase
     * 
     * @param body
     *            Información necesaria para creación de casos (required)
     * @param caseType
     *            Tipología del caso: - **reclamation** - Reclamaciones e Incidencias - **newUser** - Nuevo usuario - **techIncidence** - Incidencia
     *            técnica telefonía móvil (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call addCaseCall(CasesRequest body, String caseType, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/cases";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        if (caseType != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("caseType", caseType));

        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = { "application/json" };
        final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null)
            localVarHeaderParams.put("Accept", localVarAccept);

        final String[] localVarContentTypes = { "application/json" };
        final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);
        localVarHeaderParams.put("Content-Type", localVarContentType);

        if (progressListener != null) {
            apiClient.getHttpClient().networkInterceptors().add(new com.squareup.okhttp.Interceptor() {
                @Override
                public com.squareup.okhttp.Response intercept(com.squareup.okhttp.Interceptor.Chain chain) throws IOException {
                    com.squareup.okhttp.Response originalResponse = chain.proceed(chain.request());
                    return originalResponse.newBuilder().body(new ProgressResponseBody(originalResponse.body(), progressListener)).build();
                }
            });
        }

        String[] localVarAuthNames = new String[] { "bearer" };
        return apiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    @SuppressWarnings("rawtypes")
    private com.squareup.okhttp.Call addCaseValidateBeforeCall(CasesRequest body, String caseType,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling addCase(Async)");
        }
        // verify the required parameter 'caseType' is set
        if (caseType == null) {
            throw new ApiException("Missing the required parameter 'caseType' when calling addCase(Async)");
        }

        com.squareup.okhttp.Call call = addCaseCall(body, caseType, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Alta de caso # Creación de casos, tipología e información necesaria para cada uno de ellos: - &#x60;Reclamaciones e Incidencias&#x60; -
     * **name** &#x3D;&gt; Nombre del cliente - **surname** &#x3D;&gt; Apellidos del cliente - **phone** &#x3D;&gt; Línea afectada - **idCaseCatalog**
     * &#x3D;&gt; Id de categoría de caso postventa, obtenido en la operación getCCases. - **accountId** &#x3D;&gt; Id de cliente - **assetId**
     * &#x3D;&gt; Id de activo - **billingCode** &#x3D;&gt; Código de facturación, obtenido en la operación loginAPI - **affectedLines** &#x3D;&gt;
     * Intervalo de líneas afectadas - **comment** &#x3D;&gt; Comentario - **attachment** &#x3D;&gt; Fichero adjunto en formato base64 **requeridos:**
     * _idCaseCatalog, affectedLines, comment, billingCode_ - &#x60;Nuevo usuario&#x60; - **name** &#x3D;&gt; Nombre del nuevo usuario - **surname**
     * &#x3D;&gt; Apellidos del nuevo usuario - **email** &#x3D;&gt; Email - **phone** &#x3D;&gt; Teléfono - **documentType** &#x3D;&gt; Tipo de
     * documento - **documentNumber** &#x3D;&gt; Número de documento **requeridos:** _name, surname, email, phone, documentType, documentNumber_ -
     * &#x60;Incidencia técnica telefonía móvil&#x60; - **billingCode** &#x3D;&gt; Código de facturación, obtenido en la operación loginAPI -
     * **comment** &#x3D;&gt; Comentario - **orderItemId** &#x3D;&gt; Id de orden **requeridos:** _comment, orderItemId_
     * 
     * @param body
     *            Información necesaria para creación de casos (required)
     * @param caseType
     *            Tipología del caso: - **reclamation** - Reclamaciones e Incidencias - **newUser** - Nuevo usuario - **techIncidence** - Incidencia
     *            técnica telefonía móvil (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String addCase(CasesRequest body, String caseType) throws ApiException {
        ApiResponse<String> resp = addCaseWithHttpInfo(body, caseType);
        return resp.getData();
    }

    /**
     * Alta de caso # Creación de casos, tipología e información necesaria para cada uno de ellos: - &#x60;Reclamaciones e Incidencias&#x60; -
     * **name** &#x3D;&gt; Nombre del cliente - **surname** &#x3D;&gt; Apellidos del cliente - **phone** &#x3D;&gt; Línea afectada - **idCaseCatalog**
     * &#x3D;&gt; Id de categoría de caso postventa, obtenido en la operación getCCases. - **accountId** &#x3D;&gt; Id de cliente - **assetId**
     * &#x3D;&gt; Id de activo - **billingCode** &#x3D;&gt; Código de facturación, obtenido en la operación loginAPI - **affectedLines** &#x3D;&gt;
     * Intervalo de líneas afectadas - **comment** &#x3D;&gt; Comentario - **attachment** &#x3D;&gt; Fichero adjunto en formato base64 **requeridos:**
     * _idCaseCatalog, affectedLines, comment, billingCode_ - &#x60;Nuevo usuario&#x60; - **name** &#x3D;&gt; Nombre del nuevo usuario - **surname**
     * &#x3D;&gt; Apellidos del nuevo usuario - **email** &#x3D;&gt; Email - **phone** &#x3D;&gt; Teléfono - **documentType** &#x3D;&gt; Tipo de
     * documento - **documentNumber** &#x3D;&gt; Número de documento **requeridos:** _name, surname, email, phone, documentType, documentNumber_ -
     * &#x60;Incidencia técnica telefonía móvil&#x60; - **billingCode** &#x3D;&gt; Código de facturación, obtenido en la operación loginAPI -
     * **comment** &#x3D;&gt; Comentario - **orderItemId** &#x3D;&gt; Id de orden **requeridos:** _comment, orderItemId_
     * 
     * @param body
     *            Información necesaria para creación de casos (required)
     * @param caseType
     *            Tipología del caso: - **reclamation** - Reclamaciones e Incidencias - **newUser** - Nuevo usuario - **techIncidence** - Incidencia
     *            técnica telefonía móvil (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> addCaseWithHttpInfo(CasesRequest body, String caseType) throws ApiException {
        com.squareup.okhttp.Call call = addCaseValidateBeforeCall(body, caseType, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Alta de caso (asynchronously) # Creación de casos, tipología e información necesaria para cada uno de ellos: - &#x60;Reclamaciones e
     * Incidencias&#x60; - **name** &#x3D;&gt; Nombre del cliente - **surname** &#x3D;&gt; Apellidos del cliente - **phone** &#x3D;&gt; Línea afectada
     * - **idCaseCatalog** &#x3D;&gt; Id de categoría de caso postventa, obtenido en la operación getCCases. - **accountId** &#x3D;&gt; Id de cliente
     * - **assetId** &#x3D;&gt; Id de activo - **billingCode** &#x3D;&gt; Código de facturación, obtenido en la operación loginAPI - **affectedLines**
     * &#x3D;&gt; Intervalo de líneas afectadas - **comment** &#x3D;&gt; Comentario - **attachment** &#x3D;&gt; Fichero adjunto en formato base64
     * **requeridos:** _idCaseCatalog, affectedLines, comment, billingCode_ - &#x60;Nuevo usuario&#x60; - **name** &#x3D;&gt; Nombre del nuevo usuario
     * - **surname** &#x3D;&gt; Apellidos del nuevo usuario - **email** &#x3D;&gt; Email - **phone** &#x3D;&gt; Teléfono - **documentType** &#x3D;&gt;
     * Tipo de documento - **documentNumber** &#x3D;&gt; Número de documento **requeridos:** _name, surname, email, phone, documentType,
     * documentNumber_ - &#x60;Incidencia técnica telefonía móvil&#x60; - **billingCode** &#x3D;&gt; Código de facturación, obtenido en la operación
     * loginAPI - **comment** &#x3D;&gt; Comentario - **orderItemId** &#x3D;&gt; Id de orden **requeridos:** _comment, orderItemId_
     * 
     * @param body
     *            Información necesaria para creación de casos (required)
     * @param caseType
     *            Tipología del caso: - **reclamation** - Reclamaciones e Incidencias - **newUser** - Nuevo usuario - **techIncidence** - Incidencia
     *            técnica telefonía móvil (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call addCaseAsync(CasesRequest body, String caseType, final ApiCallback<String> callback) throws ApiException {

        ProgressResponseBody.ProgressListener progressListener = null;
        ProgressRequestBody.ProgressRequestListener progressRequestListener = null;

        if (callback != null) {
            progressListener = new ProgressResponseBody.ProgressListener() {
                @Override
                public void update(long bytesRead, long contentLength, boolean done) {
                    callback.onDownloadProgress(bytesRead, contentLength, done);
                }
            };

            progressRequestListener = new ProgressRequestBody.ProgressRequestListener() {
                @Override
                public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
                    callback.onUploadProgress(bytesWritten, contentLength, done);
                }
            };
        }

        com.squareup.okhttp.Call call = addCaseValidateBeforeCall(body, caseType, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for addCaseAttachment
     * 
     * @param body
     *            Alta de Adjuntos del Caso (required)
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call addCaseAttachmentCall(NewCaseAttachment body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/cases/{id}/attachments".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();

        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = { "application/json" };
        final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null)
            localVarHeaderParams.put("Accept", localVarAccept);

        final String[] localVarContentTypes = { "application/json" };
        final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);
        localVarHeaderParams.put("Content-Type", localVarContentType);

        if (progressListener != null) {
            apiClient.getHttpClient().networkInterceptors().add(new com.squareup.okhttp.Interceptor() {
                @Override
                public com.squareup.okhttp.Response intercept(com.squareup.okhttp.Interceptor.Chain chain) throws IOException {
                    com.squareup.okhttp.Response originalResponse = chain.proceed(chain.request());
                    return originalResponse.newBuilder().body(new ProgressResponseBody(originalResponse.body(), progressListener)).build();
                }
            });
        }

        String[] localVarAuthNames = new String[] { "bearer" };
        return apiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    @SuppressWarnings("rawtypes")
    private com.squareup.okhttp.Call addCaseAttachmentValidateBeforeCall(NewCaseAttachment body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling addCaseAttachment(Async)");
        }
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling addCaseAttachment(Async)");
        }

        com.squareup.okhttp.Call call = addCaseAttachmentCall(body, id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Solicitud de adjunto en el caso Dependencias: - El caso debe existir, si se trata de un caso nuevo deberá ser creado previamente mediante el
     * servicio &#x60;/cases POST&#x60;
     * 
     * @param body
     *            Alta de Adjuntos del Caso (required)
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String addCaseAttachment(NewCaseAttachment body, String id) throws ApiException {
        ApiResponse<String> resp = addCaseAttachmentWithHttpInfo(body, id);
        return resp.getData();
    }

    /**
     * Solicitud de adjunto en el caso Dependencias: - El caso debe existir, si se trata de un caso nuevo deberá ser creado previamente mediante el
     * servicio &#x60;/cases POST&#x60;
     * 
     * @param body
     *            Alta de Adjuntos del Caso (required)
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> addCaseAttachmentWithHttpInfo(NewCaseAttachment body, String id) throws ApiException {
        com.squareup.okhttp.Call call = addCaseAttachmentValidateBeforeCall(body, id, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Solicitud de adjunto en el caso (asynchronously) Dependencias: - El caso debe existir, si se trata de un caso nuevo deberá ser creado
     * previamente mediante el servicio &#x60;/cases POST&#x60;
     * 
     * @param body
     *            Alta de Adjuntos del Caso (required)
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call addCaseAttachmentAsync(NewCaseAttachment body, String id, final ApiCallback<String> callback)
            throws ApiException {

        ProgressResponseBody.ProgressListener progressListener = null;
        ProgressRequestBody.ProgressRequestListener progressRequestListener = null;

        if (callback != null) {
            progressListener = new ProgressResponseBody.ProgressListener() {
                @Override
                public void update(long bytesRead, long contentLength, boolean done) {
                    callback.onDownloadProgress(bytesRead, contentLength, done);
                }
            };

            progressRequestListener = new ProgressRequestBody.ProgressRequestListener() {
                @Override
                public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
                    callback.onUploadProgress(bytesWritten, contentLength, done);
                }
            };
        }

        com.squareup.okhttp.Call call = addCaseAttachmentValidateBeforeCall(body, id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for addCaseComment
     * 
     * @param body
     *            Alta de Comentarios del Caso (required)
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call addCaseCommentCall(NewCaseComment body, String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/cases/{id}/comments".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();

        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = { "application/json" };
        final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null)
            localVarHeaderParams.put("Accept", localVarAccept);

        final String[] localVarContentTypes = { "application/json" };
        final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);
        localVarHeaderParams.put("Content-Type", localVarContentType);

        if (progressListener != null) {
            apiClient.getHttpClient().networkInterceptors().add(new com.squareup.okhttp.Interceptor() {
                @Override
                public com.squareup.okhttp.Response intercept(com.squareup.okhttp.Interceptor.Chain chain) throws IOException {
                    com.squareup.okhttp.Response originalResponse = chain.proceed(chain.request());
                    return originalResponse.newBuilder().body(new ProgressResponseBody(originalResponse.body(), progressListener)).build();
                }
            });
        }

        String[] localVarAuthNames = new String[] { "bearer" };
        return apiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    @SuppressWarnings("rawtypes")
    private com.squareup.okhttp.Call addCaseCommentValidateBeforeCall(NewCaseComment body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling addCaseComment(Async)");
        }
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling addCaseComment(Async)");
        }

        com.squareup.okhttp.Call call = addCaseCommentCall(body, id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Solicitud de comentario en el caso Dependencias: - El caso debe existir, si se trata de un caso nuevo deberá ser creado previamente mediante el
     * servicio &#x60;/cases POST&#x60;
     * 
     * @param body
     *            Alta de Comentarios del Caso (required)
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String addCaseComment(NewCaseComment body, String id) throws ApiException {
        ApiResponse<String> resp = addCaseCommentWithHttpInfo(body, id);
        return resp.getData();
    }

    /**
     * Solicitud de comentario en el caso Dependencias: - El caso debe existir, si se trata de un caso nuevo deberá ser creado previamente mediante el
     * servicio &#x60;/cases POST&#x60;
     * 
     * @param body
     *            Alta de Comentarios del Caso (required)
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> addCaseCommentWithHttpInfo(NewCaseComment body, String id) throws ApiException {
        com.squareup.okhttp.Call call = addCaseCommentValidateBeforeCall(body, id, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Solicitud de comentario en el caso (asynchronously) Dependencias: - El caso debe existir, si se trata de un caso nuevo deberá ser creado
     * previamente mediante el servicio &#x60;/cases POST&#x60;
     * 
     * @param body
     *            Alta de Comentarios del Caso (required)
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call addCaseCommentAsync(NewCaseComment body, String id, final ApiCallback<String> callback) throws ApiException {

        ProgressResponseBody.ProgressListener progressListener = null;
        ProgressRequestBody.ProgressRequestListener progressRequestListener = null;

        if (callback != null) {
            progressListener = new ProgressResponseBody.ProgressListener() {
                @Override
                public void update(long bytesRead, long contentLength, boolean done) {
                    callback.onDownloadProgress(bytesRead, contentLength, done);
                }
            };

            progressRequestListener = new ProgressRequestBody.ProgressRequestListener() {
                @Override
                public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
                    callback.onUploadProgress(bytesWritten, contentLength, done);
                }
            };
        }

        com.squareup.okhttp.Call call = addCaseCommentValidateBeforeCall(body, id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for deleteCaseAttachment
     * 
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @param idAtt
     *            ID del Adjunto (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call deleteCaseAttachmentCall(String id, String idAtt, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/cases/{id}/attachments/{idAtt}".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()))
                .replaceAll("\\{" + "idAtt" + "\\}", apiClient.escapeString(idAtt.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();

        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = { "application/json" };
        final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null)
            localVarHeaderParams.put("Accept", localVarAccept);

        final String[] localVarContentTypes = {

        };
        final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);
        localVarHeaderParams.put("Content-Type", localVarContentType);

        if (progressListener != null) {
            apiClient.getHttpClient().networkInterceptors().add(new com.squareup.okhttp.Interceptor() {
                @Override
                public com.squareup.okhttp.Response intercept(com.squareup.okhttp.Interceptor.Chain chain) throws IOException {
                    com.squareup.okhttp.Response originalResponse = chain.proceed(chain.request());
                    return originalResponse.newBuilder().body(new ProgressResponseBody(originalResponse.body(), progressListener)).build();
                }
            });
        }

        String[] localVarAuthNames = new String[] { "bearer" };
        return apiClient.buildCall(localVarPath, "DELETE", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    @SuppressWarnings("rawtypes")
    private com.squareup.okhttp.Call deleteCaseAttachmentValidateBeforeCall(String id, String idAtt,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling deleteCaseAttachment(Async)");
        }
        // verify the required parameter 'idAtt' is set
        if (idAtt == null) {
            throw new ApiException("Missing the required parameter 'idAtt' when calling deleteCaseAttachment(Async)");
        }

        com.squareup.okhttp.Call call = deleteCaseAttachmentCall(id, idAtt, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Solicitud de borrado del adjunto en el caso Dependencias: - El caso debe existir, si se trata de un caso nuevo deberá ser creado previamente
     * mediante el servicio &#x60;/cases POST&#x60; - El adjunto debe existir y ser el propietario del mismo, si se trata de un adjunto nuevo deberá
     * ser creado previamente mediante el servicio &#x60;/cases/{id}/attachments POST&#x60;
     * 
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @param idAtt
     *            ID del Adjunto (Id de 18 caracteres) (required)
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public void deleteCaseAttachment(String id, String idAtt) throws ApiException {
        deleteCaseAttachmentWithHttpInfo(id, idAtt);
    }

    /**
     * Solicitud de borrado del adjunto en el caso Dependencias: - El caso debe existir, si se trata de un caso nuevo deberá ser creado previamente
     * mediante el servicio &#x60;/cases POST&#x60; - El adjunto debe existir y ser el propietario del mismo, si se trata de un adjunto nuevo deberá
     * ser creado previamente mediante el servicio &#x60;/cases/{id}/attachments POST&#x60;
     * 
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @param idAtt
     *            ID del Adjunto (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<Void> deleteCaseAttachmentWithHttpInfo(String id, String idAtt) throws ApiException {
        com.squareup.okhttp.Call call = deleteCaseAttachmentValidateBeforeCall(id, idAtt, null, null);
        return apiClient.execute(call);
    }

    /**
     * Solicitud de borrado del adjunto en el caso (asynchronously) Dependencias: - El caso debe existir, si se trata de un caso nuevo deberá ser
     * creado previamente mediante el servicio &#x60;/cases POST&#x60; - El adjunto debe existir y ser el propietario del mismo, si se trata de un
     * adjunto nuevo deberá ser creado previamente mediante el servicio &#x60;/cases/{id}/attachments POST&#x60;
     * 
     * @param id
     *            ID del Caso (Id de 18 caracteres) (required)
     * @param idAtt
     *            ID del Adjunto (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call deleteCaseAttachmentAsync(String id, String idAtt, final ApiCallback<Void> callback) throws ApiException {

        ProgressResponseBody.ProgressListener progressListener = null;
        ProgressRequestBody.ProgressRequestListener progressRequestListener = null;

        if (callback != null) {
            progressListener = new ProgressResponseBody.ProgressListener() {
                @Override
                public void update(long bytesRead, long contentLength, boolean done) {
                    callback.onDownloadProgress(bytesRead, contentLength, done);
                }
            };

            progressRequestListener = new ProgressRequestBody.ProgressRequestListener() {
                @Override
                public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
                    callback.onUploadProgress(bytesWritten, contentLength, done);
                }
            };
        }

        com.squareup.okhttp.Call call = deleteCaseAttachmentValidateBeforeCall(id, idAtt, progressListener, progressRequestListener);
        apiClient.executeAsync(call, callback);
        return call;
    }

    /**
     * Build call for getCaseAttachmentsById
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getCaseAttachmentsByIdCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/cases/{id}/attachments".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();

        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = { "application/json" };
        final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null)
            localVarHeaderParams.put("Accept", localVarAccept);

        final String[] localVarContentTypes = {

        };
        final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);
        localVarHeaderParams.put("Content-Type", localVarContentType);

        if (progressListener != null) {
            apiClient.getHttpClient().networkInterceptors().add(new com.squareup.okhttp.Interceptor() {
                @Override
                public com.squareup.okhttp.Response intercept(com.squareup.okhttp.Interceptor.Chain chain) throws IOException {
                    com.squareup.okhttp.Response originalResponse = chain.proceed(chain.request());
                    return originalResponse.newBuilder().body(new ProgressResponseBody(originalResponse.body(), progressListener)).build();
                }
            });
        }

        String[] localVarAuthNames = new String[] { "bearer" };
        return apiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    @SuppressWarnings("rawtypes")
    private com.squareup.okhttp.Call getCaseAttachmentsByIdValidateBeforeCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getCaseAttachmentsById(Async)");
        }

        com.squareup.okhttp.Call call = getCaseAttachmentsByIdCall(id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta adjuntos del caso por Id del Caso ## **Funcionalidad** Consulta información de los adjuntos de un caso por Id del mismo. &lt;br&gt; ##
     * **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @return CaseAttachmentList
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public CaseAttachmentList getCaseAttachmentsById(String id) throws ApiException {
        ApiResponse<CaseAttachmentList> resp = getCaseAttachmentsByIdWithHttpInfo(id);
        return resp.getData();
    }

    /**
     * Consulta adjuntos del caso por Id del Caso ## **Funcionalidad** Consulta información de los adjuntos de un caso por Id del mismo. &lt;br&gt; ##
     * **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;CaseAttachmentList&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<CaseAttachmentList> getCaseAttachmentsByIdWithHttpInfo(String id) throws ApiException {
        com.squareup.okhttp.Call call = getCaseAttachmentsByIdValidateBeforeCall(id, null, null);
        Type localVarReturnType = new TypeToken<CaseAttachmentList>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta adjuntos del caso por Id del Caso (asynchronously) ## **Funcionalidad** Consulta información de los adjuntos de un caso por Id del
     * mismo. &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso
     * &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getCaseAttachmentsByIdAsync(String id, final ApiCallback<CaseAttachmentList> callback) throws ApiException {

        ProgressResponseBody.ProgressListener progressListener = null;
        ProgressRequestBody.ProgressRequestListener progressRequestListener = null;

        if (callback != null) {
            progressListener = new ProgressResponseBody.ProgressListener() {
                @Override
                public void update(long bytesRead, long contentLength, boolean done) {
                    callback.onDownloadProgress(bytesRead, contentLength, done);
                }
            };

            progressRequestListener = new ProgressRequestBody.ProgressRequestListener() {
                @Override
                public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
                    callback.onUploadProgress(bytesWritten, contentLength, done);
                }
            };
        }

        com.squareup.okhttp.Call call = getCaseAttachmentsByIdValidateBeforeCall(id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<CaseAttachmentList>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getCaseById
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getCaseByIdCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/cases/{id}".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();

        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = { "application/json" };
        final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null)
            localVarHeaderParams.put("Accept", localVarAccept);

        final String[] localVarContentTypes = {

        };
        final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);
        localVarHeaderParams.put("Content-Type", localVarContentType);

        if (progressListener != null) {
            apiClient.getHttpClient().networkInterceptors().add(new com.squareup.okhttp.Interceptor() {
                @Override
                public com.squareup.okhttp.Response intercept(com.squareup.okhttp.Interceptor.Chain chain) throws IOException {
                    com.squareup.okhttp.Response originalResponse = chain.proceed(chain.request());
                    return originalResponse.newBuilder().body(new ProgressResponseBody(originalResponse.body(), progressListener)).build();
                }
            });
        }

        String[] localVarAuthNames = new String[] { "bearer" };
        return apiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    @SuppressWarnings("rawtypes")
    private com.squareup.okhttp.Call getCaseByIdValidateBeforeCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getCaseById(Async)");
        }

        com.squareup.okhttp.Call call = getCaseByIdCall(id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta caso por Id ## **Funcionalidad** Consulta información de un caso por Id del mismo. &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo |
     * Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @return CaseListRows
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public CaseListRows getCaseById(String id) throws ApiException {
        ApiResponse<CaseListRows> resp = getCaseByIdWithHttpInfo(id);
        return resp.getData();
    }

    /**
     * Consulta caso por Id ## **Funcionalidad** Consulta información de un caso por Id del mismo. &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo |
     * Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;CaseListRows&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<CaseListRows> getCaseByIdWithHttpInfo(String id) throws ApiException {
        com.squareup.okhttp.Call call = getCaseByIdValidateBeforeCall(id, null, null);
        Type localVarReturnType = new TypeToken<CaseListRows>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta caso por Id (asynchronously) ## **Funcionalidad** Consulta información de un caso por Id del mismo. &lt;br&gt; ## **Parámetros** ## |
     * Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getCaseByIdAsync(String id, final ApiCallback<CaseListRows> callback) throws ApiException {

        ProgressResponseBody.ProgressListener progressListener = null;
        ProgressRequestBody.ProgressRequestListener progressRequestListener = null;

        if (callback != null) {
            progressListener = new ProgressResponseBody.ProgressListener() {
                @Override
                public void update(long bytesRead, long contentLength, boolean done) {
                    callback.onDownloadProgress(bytesRead, contentLength, done);
                }
            };

            progressRequestListener = new ProgressRequestBody.ProgressRequestListener() {
                @Override
                public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
                    callback.onUploadProgress(bytesWritten, contentLength, done);
                }
            };
        }

        com.squareup.okhttp.Call call = getCaseByIdValidateBeforeCall(id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<CaseListRows>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getCaseCommentsById
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getCaseCommentsByIdCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/cases/{id}/comments".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();

        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = { "application/json" };
        final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null)
            localVarHeaderParams.put("Accept", localVarAccept);

        final String[] localVarContentTypes = {

        };
        final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);
        localVarHeaderParams.put("Content-Type", localVarContentType);

        if (progressListener != null) {
            apiClient.getHttpClient().networkInterceptors().add(new com.squareup.okhttp.Interceptor() {
                @Override
                public com.squareup.okhttp.Response intercept(com.squareup.okhttp.Interceptor.Chain chain) throws IOException {
                    com.squareup.okhttp.Response originalResponse = chain.proceed(chain.request());
                    return originalResponse.newBuilder().body(new ProgressResponseBody(originalResponse.body(), progressListener)).build();
                }
            });
        }

        String[] localVarAuthNames = new String[] { "bearer" };
        return apiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    @SuppressWarnings("rawtypes")
    private com.squareup.okhttp.Call getCaseCommentsByIdValidateBeforeCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getCaseCommentsById(Async)");
        }

        com.squareup.okhttp.Call call = getCaseCommentsByIdCall(id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta comentarios del caso por Id del Caso ## **Funcionalidad** Consulta información de los comentarios de un caso por Id del mismo.
     * &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @return CaseCommentList
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public CaseCommentList getCaseCommentsById(String id) throws ApiException {
        ApiResponse<CaseCommentList> resp = getCaseCommentsByIdWithHttpInfo(id);
        return resp.getData();
    }

    /**
     * Consulta comentarios del caso por Id del Caso ## **Funcionalidad** Consulta información de los comentarios de un caso por Id del mismo.
     * &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;CaseCommentList&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<CaseCommentList> getCaseCommentsByIdWithHttpInfo(String id) throws ApiException {
        com.squareup.okhttp.Call call = getCaseCommentsByIdValidateBeforeCall(id, null, null);
        Type localVarReturnType = new TypeToken<CaseCommentList>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta comentarios del caso por Id del Caso (asynchronously) ## **Funcionalidad** Consulta información de los comentarios de un caso por Id
     * del mismo. &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso
     * &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getCaseCommentsByIdAsync(String id, final ApiCallback<CaseCommentList> callback) throws ApiException {

        ProgressResponseBody.ProgressListener progressListener = null;
        ProgressRequestBody.ProgressRequestListener progressRequestListener = null;

        if (callback != null) {
            progressListener = new ProgressResponseBody.ProgressListener() {
                @Override
                public void update(long bytesRead, long contentLength, boolean done) {
                    callback.onDownloadProgress(bytesRead, contentLength, done);
                }
            };

            progressRequestListener = new ProgressRequestBody.ProgressRequestListener() {
                @Override
                public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
                    callback.onUploadProgress(bytesWritten, contentLength, done);
                }
            };
        }

        com.squareup.okhttp.Call call = getCaseCommentsByIdValidateBeforeCall(id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<CaseCommentList>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getCaseHistoryById
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getCaseHistoryByIdCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/cases/{id}/history".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();

        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = { "application/json" };
        final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null)
            localVarHeaderParams.put("Accept", localVarAccept);

        final String[] localVarContentTypes = {

        };
        final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);
        localVarHeaderParams.put("Content-Type", localVarContentType);

        if (progressListener != null) {
            apiClient.getHttpClient().networkInterceptors().add(new com.squareup.okhttp.Interceptor() {
                @Override
                public com.squareup.okhttp.Response intercept(com.squareup.okhttp.Interceptor.Chain chain) throws IOException {
                    com.squareup.okhttp.Response originalResponse = chain.proceed(chain.request());
                    return originalResponse.newBuilder().body(new ProgressResponseBody(originalResponse.body(), progressListener)).build();
                }
            });
        }

        String[] localVarAuthNames = new String[] { "bearer" };
        return apiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    @SuppressWarnings("rawtypes")
    private com.squareup.okhttp.Call getCaseHistoryByIdValidateBeforeCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getCaseHistoryById(Async)");
        }

        com.squareup.okhttp.Call call = getCaseHistoryByIdCall(id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta el histórico del caso por Id del Caso ## **Funcionalidad** Consulta información del histórico de un caso por Id del mismo. &lt;br&gt;
     * ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @return CaseHistoryList
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public CaseHistoryList getCaseHistoryById(String id) throws ApiException {
        ApiResponse<CaseHistoryList> resp = getCaseHistoryByIdWithHttpInfo(id);
        return resp.getData();
    }

    /**
     * Consulta el histórico del caso por Id del Caso ## **Funcionalidad** Consulta información del histórico de un caso por Id del mismo. &lt;br&gt;
     * ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;CaseHistoryList&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<CaseHistoryList> getCaseHistoryByIdWithHttpInfo(String id) throws ApiException {
        com.squareup.okhttp.Call call = getCaseHistoryByIdValidateBeforeCall(id, null, null);
        Type localVarReturnType = new TypeToken<CaseHistoryList>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta el histórico del caso por Id del Caso (asynchronously) ## **Funcionalidad** Consulta información del histórico de un caso por Id del
     * mismo. &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso
     * &lt;br&gt;
     * 
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getCaseHistoryByIdAsync(String id, final ApiCallback<CaseHistoryList> callback) throws ApiException {

        ProgressResponseBody.ProgressListener progressListener = null;
        ProgressRequestBody.ProgressRequestListener progressRequestListener = null;

        if (callback != null) {
            progressListener = new ProgressResponseBody.ProgressListener() {
                @Override
                public void update(long bytesRead, long contentLength, boolean done) {
                    callback.onDownloadProgress(bytesRead, contentLength, done);
                }
            };

            progressRequestListener = new ProgressRequestBody.ProgressRequestListener() {
                @Override
                public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
                    callback.onUploadProgress(bytesWritten, contentLength, done);
                }
            };
        }

        com.squareup.okhttp.Call call = getCaseHistoryByIdValidateBeforeCall(id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<CaseHistoryList>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getCaseList
     * 
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param caseType
     *            Tipología del caso (optional)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getCaseListCall(BigDecimal rowsPerPage, BigDecimal actualPage, LocalDate iniDate, LocalDate endDate,
            String caseType, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/cases";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        if (rowsPerPage != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("rowsPerPage", rowsPerPage));
        if (actualPage != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("actualPage", actualPage));
        if (iniDate != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("iniDate", iniDate));
        if (endDate != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("endDate", endDate));
        if (caseType != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("caseType", caseType));

        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = { "application/json" };
        final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null)
            localVarHeaderParams.put("Accept", localVarAccept);

        final String[] localVarContentTypes = {

        };
        final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);
        localVarHeaderParams.put("Content-Type", localVarContentType);

        if (progressListener != null) {
            apiClient.getHttpClient().networkInterceptors().add(new com.squareup.okhttp.Interceptor() {
                @Override
                public com.squareup.okhttp.Response intercept(com.squareup.okhttp.Interceptor.Chain chain) throws IOException {
                    com.squareup.okhttp.Response originalResponse = chain.proceed(chain.request());
                    return originalResponse.newBuilder().body(new ProgressResponseBody(originalResponse.body(), progressListener)).build();
                }
            });
        }

        String[] localVarAuthNames = new String[] { "bearer" };
        return apiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    @SuppressWarnings("rawtypes")
    private com.squareup.okhttp.Call getCaseListValidateBeforeCall(BigDecimal rowsPerPage, BigDecimal actualPage, LocalDate iniDate,
            LocalDate endDate, String caseType, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'rowsPerPage' is set
        if (rowsPerPage == null) {
            throw new ApiException("Missing the required parameter 'rowsPerPage' when calling getCaseList(Async)");
        }
        // verify the required parameter 'actualPage' is set
        if (actualPage == null) {
            throw new ApiException("Missing the required parameter 'actualPage' when calling getCaseList(Async)");
        }

        com.squareup.okhttp.Call call = getCaseListCall(rowsPerPage, actualPage, iniDate, endDate, caseType, progressListener,
                progressRequestListener);
        return call;

    }

    /**
     * Consulta casos del Cableoperador ## **Funcionalidad** Consulta información de casos de un Cableoperador &lt;br&gt; ## **Parámetros**
     * Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * query - Parámetros que se añaden a la URL. Por
     * ejemplo, en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## |
     * Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- |
     * | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina | iniDate | query | No | Fecha de
     * inicio del intervalo | endDate | query | No | Fecha de fin del intervalo | caseType | query | No | Tipología del caso &lt;br&gt;
     * 
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param caseType
     *            Tipología del caso (optional)
     * @return CasesResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public CasesResponse getCaseList(BigDecimal rowsPerPage, BigDecimal actualPage, LocalDate iniDate, LocalDate endDate, String caseType)
            throws ApiException {
        ApiResponse<CasesResponse> resp = getCaseListWithHttpInfo(rowsPerPage, actualPage, iniDate, endDate, caseType);
        return resp.getData();
    }

    /**
     * Consulta casos del Cableoperador ## **Funcionalidad** Consulta información de casos de un Cableoperador &lt;br&gt; ## **Parámetros**
     * Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * query - Parámetros que se añaden a la URL. Por
     * ejemplo, en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## |
     * Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- |
     * | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina | iniDate | query | No | Fecha de
     * inicio del intervalo | endDate | query | No | Fecha de fin del intervalo | caseType | query | No | Tipología del caso &lt;br&gt;
     * 
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param caseType
     *            Tipología del caso (optional)
     * @return ApiResponse&lt;CasesResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<CasesResponse> getCaseListWithHttpInfo(BigDecimal rowsPerPage, BigDecimal actualPage, LocalDate iniDate, LocalDate endDate,
            String caseType) throws ApiException {
        com.squareup.okhttp.Call call = getCaseListValidateBeforeCall(rowsPerPage, actualPage, iniDate, endDate, caseType, null, null);
        Type localVarReturnType = new TypeToken<CasesResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta casos del Cableoperador (asynchronously) ## **Funcionalidad** Consulta información de casos de un Cableoperador &lt;br&gt; ##
     * **Parámetros** Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * query - Parámetros que se añaden a la
     * URL. Por ejemplo, en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ##
     * | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | -------------------------------------
     * | | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina | iniDate | query | No | Fecha de
     * inicio del intervalo | endDate | query | No | Fecha de fin del intervalo | caseType | query | No | Tipología del caso &lt;br&gt;
     * 
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param caseType
     *            Tipología del caso (optional)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getCaseListAsync(BigDecimal rowsPerPage, BigDecimal actualPage, LocalDate iniDate, LocalDate endDate,
            String caseType, final ApiCallback<CasesResponse> callback) throws ApiException {

        ProgressResponseBody.ProgressListener progressListener = null;
        ProgressRequestBody.ProgressRequestListener progressRequestListener = null;

        if (callback != null) {
            progressListener = new ProgressResponseBody.ProgressListener() {
                @Override
                public void update(long bytesRead, long contentLength, boolean done) {
                    callback.onDownloadProgress(bytesRead, contentLength, done);
                }
            };

            progressRequestListener = new ProgressRequestBody.ProgressRequestListener() {
                @Override
                public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
                    callback.onUploadProgress(bytesWritten, contentLength, done);
                }
            };
        }

        com.squareup.okhttp.Call call = getCaseListValidateBeforeCall(rowsPerPage, actualPage, iniDate, endDate, caseType, progressListener,
                progressRequestListener);
        Type localVarReturnType = new TypeToken<CasesResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for patchCaseById
     * 
     * @param body
     *            Campos para actualizar en el caso (required)
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call patchCaseByIdCall(UpdateCase body, String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/cases/{id}".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();

        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = { "application/json" };
        final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null)
            localVarHeaderParams.put("Accept", localVarAccept);

        final String[] localVarContentTypes = { "application/json" };
        final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);
        localVarHeaderParams.put("Content-Type", localVarContentType);

        if (progressListener != null) {
            apiClient.getHttpClient().networkInterceptors().add(new com.squareup.okhttp.Interceptor() {
                @Override
                public com.squareup.okhttp.Response intercept(com.squareup.okhttp.Interceptor.Chain chain) throws IOException {
                    com.squareup.okhttp.Response originalResponse = chain.proceed(chain.request());
                    return originalResponse.newBuilder().body(new ProgressResponseBody(originalResponse.body(), progressListener)).build();
                }
            });
        }

        String[] localVarAuthNames = new String[] { "bearer" };
        return apiClient.buildCall(localVarPath, "PATCH", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    @SuppressWarnings("rawtypes")
    private com.squareup.okhttp.Call patchCaseByIdValidateBeforeCall(UpdateCase body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling patchCaseById(Async)");
        }
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling patchCaseById(Async)");
        }

        com.squareup.okhttp.Call call = patchCaseByIdCall(body, id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Actualiza caso por Id ## **Funcionalidad** Actualiza información de un caso por Id del mismo. &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo
     * | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param body
     *            Campos para actualizar en el caso (required)
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String patchCaseById(UpdateCase body, String id) throws ApiException {
        ApiResponse<String> resp = patchCaseByIdWithHttpInfo(body, id);
        return resp.getData();
    }

    /**
     * Actualiza caso por Id ## **Funcionalidad** Actualiza información de un caso por Id del mismo. &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo
     * | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param body
     *            Campos para actualizar en el caso (required)
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> patchCaseByIdWithHttpInfo(UpdateCase body, String id) throws ApiException {
        com.squareup.okhttp.Call call = patchCaseByIdValidateBeforeCall(body, id, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Actualiza caso por Id (asynchronously) ## **Funcionalidad** Actualiza información de un caso por Id del mismo. &lt;br&gt; ## **Parámetros** ##
     * | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de caso &lt;br&gt;
     * 
     * @param body
     *            Campos para actualizar en el caso (required)
     * @param id
     *            Id del caso (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call patchCaseByIdAsync(UpdateCase body, String id, final ApiCallback<String> callback) throws ApiException {

        ProgressResponseBody.ProgressListener progressListener = null;
        ProgressRequestBody.ProgressRequestListener progressRequestListener = null;

        if (callback != null) {
            progressListener = new ProgressResponseBody.ProgressListener() {
                @Override
                public void update(long bytesRead, long contentLength, boolean done) {
                    callback.onDownloadProgress(bytesRead, contentLength, done);
                }
            };

            progressRequestListener = new ProgressRequestBody.ProgressRequestListener() {
                @Override
                public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
                    callback.onUploadProgress(bytesWritten, contentLength, done);
                }
            };
        }

        com.squareup.okhttp.Call call = patchCaseByIdValidateBeforeCall(body, id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }
}
