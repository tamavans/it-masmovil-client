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
import es.gossan.it.masmovil.client.model.AccountInvoices;
import es.gossan.it.masmovil.client.model.AccountRequest;
import es.gossan.it.masmovil.client.model.AccountRow;
import es.gossan.it.masmovil.client.model.AccountsFavcodeBody;
import es.gossan.it.masmovil.client.model.AccountsResponse;
import es.gossan.it.masmovil.client.model.AssetsCLResponse;
import es.gossan.it.masmovil.client.model.AssetsMLResponse;
import es.gossan.it.masmovil.client.model.AssetsResponse;
import es.gossan.it.masmovil.client.model.BillingAccountResponse;
import es.gossan.it.masmovil.client.model.CasesResponse;
import es.gossan.it.masmovil.client.model.NewLimitRequest;
import es.gossan.it.masmovil.client.model.NewLineRequest;
import es.gossan.it.masmovil.client.model.OrdersResponse;
import es.gossan.it.masmovil.client.model.PortOutResponse;
import es.gossan.it.masmovil.client.model.UpdateAccountRequest;

public class CuentaApi {
    private ApiClient apiClient;

    public CuentaApi() {
        this(Configuration.getDefaultApiClient());
    }

    public CuentaApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Build call for addAccount
     * 
     * @param body
     *            Actualización de Cliente Residencial (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call addAccountCall(AccountRequest body, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v2/accounts";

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
    private com.squareup.okhttp.Call addAccountValidateBeforeCall(AccountRequest body, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling addAccount(Async)");
        }

        com.squareup.okhttp.Call call = addAccountCall(body, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Alta de cliente residencial ## **Funcionalidad** Alta de cliente residencial de un Cableoperador. Para los campos nombre, apellidos y calle no
     * están permitidos los siguientes caracteres \&quot; &#x60; &#x27; o , &lt;br&gt; ## **Información del cliente** | Parámetro | Nombre | Requerido
     * | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | buildingPortal | Portal |
     * No | Portal (domicilio) | corporateName | Razón social | Si* | Nombre persona jurídica, si corresponde | documentNumber | DNI/NIF/NIE... | Si |
     * Número de documento identificativo | documentType | Tipo documento | Si | Tipo de documento | nationality | Nacionalidad | Si* | Nacionalidad,
     * si es Pasaporte | door | Puerta | No | Puerta (domicilio) | email | Email | Si | Email | flat | Piso | No | Piso (domicilio) | name | Nombre |
     * Si* | Nombre, si es persona física | phone | Teléfono | Si | Teléfono de contacto | postalCode | Código postal | Si | Código postal (domicilio)
     * | province | Provincia | Si | Provincia (domicilio) | region | Comunidad auto.| Si | Comunidad Autonoma (domicilio) | roadName | Nombre vía |
     * Si | Nombre de la vía (domicilio) | roadNumber | Número | Si | Número de la vía (domicilio) | roadType | Tipo vía | Si | Tipo de la vía
     * (domicilio) | stair | Escalera | No | Escalera (domicilio) | surname | Apellido | Si* | Nombre, si es persona física | town | Ciudad | Si |
     * Ciudad (domicilio) | fax | Fax | No | Fax | mobile | Movil | No | Movil | codigoExterno | Código externo | No | codigoExterno &lt;br&gt;
     * 
     * @param body
     *            Actualización de Cliente Residencial (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String addAccount(AccountRequest body) throws ApiException {
        ApiResponse<String> resp = addAccountWithHttpInfo(body);
        return resp.getData();
    }

    /**
     * Alta de cliente residencial ## **Funcionalidad** Alta de cliente residencial de un Cableoperador. Para los campos nombre, apellidos y calle no
     * están permitidos los siguientes caracteres \&quot; &#x60; &#x27; o , &lt;br&gt; ## **Información del cliente** | Parámetro | Nombre | Requerido
     * | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | buildingPortal | Portal |
     * No | Portal (domicilio) | corporateName | Razón social | Si* | Nombre persona jurídica, si corresponde | documentNumber | DNI/NIF/NIE... | Si |
     * Número de documento identificativo | documentType | Tipo documento | Si | Tipo de documento | nationality | Nacionalidad | Si* | Nacionalidad,
     * si es Pasaporte | door | Puerta | No | Puerta (domicilio) | email | Email | Si | Email | flat | Piso | No | Piso (domicilio) | name | Nombre |
     * Si* | Nombre, si es persona física | phone | Teléfono | Si | Teléfono de contacto | postalCode | Código postal | Si | Código postal (domicilio)
     * | province | Provincia | Si | Provincia (domicilio) | region | Comunidad auto.| Si | Comunidad Autonoma (domicilio) | roadName | Nombre vía |
     * Si | Nombre de la vía (domicilio) | roadNumber | Número | Si | Número de la vía (domicilio) | roadType | Tipo vía | Si | Tipo de la vía
     * (domicilio) | stair | Escalera | No | Escalera (domicilio) | surname | Apellido | Si* | Nombre, si es persona física | town | Ciudad | Si |
     * Ciudad (domicilio) | fax | Fax | No | Fax | mobile | Movil | No | Movil | codigoExterno | Código externo | No | codigoExterno &lt;br&gt;
     * 
     * @param body
     *            Actualización de Cliente Residencial (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> addAccountWithHttpInfo(AccountRequest body) throws ApiException {
        com.squareup.okhttp.Call call = addAccountValidateBeforeCall(body, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Alta de cliente residencial (asynchronously) ## **Funcionalidad** Alta de cliente residencial de un Cableoperador. Para los campos nombre,
     * apellidos y calle no están permitidos los siguientes caracteres \&quot; &#x60; &#x27; o , &lt;br&gt; ## **Información del cliente** | Parámetro
     * | Nombre | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | |
     * buildingPortal | Portal | No | Portal (domicilio) | corporateName | Razón social | Si* | Nombre persona jurídica, si corresponde |
     * documentNumber | DNI/NIF/NIE... | Si | Número de documento identificativo | documentType | Tipo documento | Si | Tipo de documento |
     * nationality | Nacionalidad | Si* | Nacionalidad, si es Pasaporte | door | Puerta | No | Puerta (domicilio) | email | Email | Si | Email | flat
     * | Piso | No | Piso (domicilio) | name | Nombre | Si* | Nombre, si es persona física | phone | Teléfono | Si | Teléfono de contacto | postalCode
     * | Código postal | Si | Código postal (domicilio) | province | Provincia | Si | Provincia (domicilio) | region | Comunidad auto.| Si | Comunidad
     * Autonoma (domicilio) | roadName | Nombre vía | Si | Nombre de la vía (domicilio) | roadNumber | Número | Si | Número de la vía (domicilio) |
     * roadType | Tipo vía | Si | Tipo de la vía (domicilio) | stair | Escalera | No | Escalera (domicilio) | surname | Apellido | Si* | Nombre, si es
     * persona física | town | Ciudad | Si | Ciudad (domicilio) | fax | Fax | No | Fax | mobile | Movil | No | Movil | codigoExterno | Código externo
     * | No | codigoExterno &lt;br&gt;
     * 
     * @param body
     *            Actualización de Cliente Residencial (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call addAccountAsync(AccountRequest body, final ApiCallback<String> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = addAccountValidateBeforeCall(body, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for addAccountFC
     * 
     * @param body
     *            Selección de cuenta de facturación favorita (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call addAccountFCCall(AccountsFavcodeBody body, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/accounts/fav-code";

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
    private com.squareup.okhttp.Call addAccountFCValidateBeforeCall(AccountsFavcodeBody body,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling addAccountFC(Async)");
        }

        com.squareup.okhttp.Call call = addAccountFCCall(body, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Selección de dirección de facturación favorita ## **Funcionalidad** Selección de dirección de facturación favorita &lt;br&gt; ## **Información
     * del cliente** | Parámetro | Nombre | Requerido | Descripción | | ----------- | ---------------- | --------------------- |
     * ------------------------------------- | | factSFId | factSFId | Si | Id Salesforce de la dirección a marcar &lt;br&gt;
     * 
     * @param body
     *            Selección de cuenta de facturación favorita (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String addAccountFC(AccountsFavcodeBody body) throws ApiException {
        ApiResponse<String> resp = addAccountFCWithHttpInfo(body);
        return resp.getData();
    }

    /**
     * Selección de dirección de facturación favorita ## **Funcionalidad** Selección de dirección de facturación favorita &lt;br&gt; ## **Información
     * del cliente** | Parámetro | Nombre | Requerido | Descripción | | ----------- | ---------------- | --------------------- |
     * ------------------------------------- | | factSFId | factSFId | Si | Id Salesforce de la dirección a marcar &lt;br&gt;
     * 
     * @param body
     *            Selección de cuenta de facturación favorita (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> addAccountFCWithHttpInfo(AccountsFavcodeBody body) throws ApiException {
        com.squareup.okhttp.Call call = addAccountFCValidateBeforeCall(body, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Selección de dirección de facturación favorita (asynchronously) ## **Funcionalidad** Selección de dirección de facturación favorita &lt;br&gt;
     * ## **Información del cliente** | Parámetro | Nombre | Requerido | Descripción | | ----------- | ---------------- | --------------------- |
     * ------------------------------------- | | factSFId | factSFId | Si | Id Salesforce de la dirección a marcar &lt;br&gt;
     * 
     * @param body
     *            Selección de cuenta de facturación favorita (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call addAccountFCAsync(AccountsFavcodeBody body, final ApiCallback<String> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = addAccountFCValidateBeforeCall(body, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for addOrderItem
     * 
     * @param body
     *            Alta de Elementos de Orden del Cliente Residencial (required)
     * @param id
     *            ID de Cliente Residencial (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call addOrderItemCall(NewLineRequest body, String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/accounts/{id}/order-items".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call addOrderItemValidateBeforeCall(NewLineRequest body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling addOrderItem(Async)");
        }
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling addOrderItem(Async)");
        }

        com.squareup.okhttp.Call call = addOrderItemCall(body, id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Solicitud de alta de producto Dependencias: - El cliente debe existir, si se trata un cliente nuevo deberá ser creado previamente mediante el
     * servicio &#x60;/accounts POST&#x60; - Consulta de catálogo, para conocer la oferta comercial correspondiente para el cableoperador debe
     * consultarse el servicio &#x60;/query-util/catalog GET&#x60; - En caso de alta de línea móvil con portabilidad deben informarse los siguientes
     * datos - &#x60;phoneNumber&#x60;: número a portar - &#x60;documentType&#x60;: tipo de documento del titular actual de la línea. Si es el valor
     * informado es CIF: - &#x60;corporateName&#x60;: obligatorio, nombre de la Empresa Si el valor informado es Pasaporte: - &#x60;nationality&#x60;:
     * obligatorio, nacionalidad - &#x60;docid&#x60;: número de documento del titular actual de la línea - &#x60;name&#x60;: nombre del titular actual
     * de la línea - &#x60;surname&#x60;: apellido del titular actual de la línea - &#x60;iccid_donante&#x60;: solo en caso de portabilidad prepago,
     * recoge el dato del iccid actual de la línea prepago a portar. - &#x60;portabilityDate&#x60; : fecha en la que se quiere ejecutar la
     * portabilidad, formato YYYY-MM-DD
     * 
     * @param body
     *            Alta de Elementos de Orden del Cliente Residencial (required)
     * @param id
     *            ID de Cliente Residencial (Id de 18 caracteres) (required)
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public void addOrderItem(NewLineRequest body, String id) throws ApiException {
        addOrderItemWithHttpInfo(body, id);
    }

    /**
     * Solicitud de alta de producto Dependencias: - El cliente debe existir, si se trata un cliente nuevo deberá ser creado previamente mediante el
     * servicio &#x60;/accounts POST&#x60; - Consulta de catálogo, para conocer la oferta comercial correspondiente para el cableoperador debe
     * consultarse el servicio &#x60;/query-util/catalog GET&#x60; - En caso de alta de línea móvil con portabilidad deben informarse los siguientes
     * datos - &#x60;phoneNumber&#x60;: número a portar - &#x60;documentType&#x60;: tipo de documento del titular actual de la línea. Si es el valor
     * informado es CIF: - &#x60;corporateName&#x60;: obligatorio, nombre de la Empresa Si el valor informado es Pasaporte: - &#x60;nationality&#x60;:
     * obligatorio, nacionalidad - &#x60;docid&#x60;: número de documento del titular actual de la línea - &#x60;name&#x60;: nombre del titular actual
     * de la línea - &#x60;surname&#x60;: apellido del titular actual de la línea - &#x60;iccid_donante&#x60;: solo en caso de portabilidad prepago,
     * recoge el dato del iccid actual de la línea prepago a portar. - &#x60;portabilityDate&#x60; : fecha en la que se quiere ejecutar la
     * portabilidad, formato YYYY-MM-DD
     * 
     * @param body
     *            Alta de Elementos de Orden del Cliente Residencial (required)
     * @param id
     *            ID de Cliente Residencial (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<Void> addOrderItemWithHttpInfo(NewLineRequest body, String id) throws ApiException {
        com.squareup.okhttp.Call call = addOrderItemValidateBeforeCall(body, id, null, null);
        return apiClient.execute(call);
    }

    /**
     * Solicitud de alta de producto (asynchronously) Dependencias: - El cliente debe existir, si se trata un cliente nuevo deberá ser creado
     * previamente mediante el servicio &#x60;/accounts POST&#x60; - Consulta de catálogo, para conocer la oferta comercial correspondiente para el
     * cableoperador debe consultarse el servicio &#x60;/query-util/catalog GET&#x60; - En caso de alta de línea móvil con portabilidad deben
     * informarse los siguientes datos - &#x60;phoneNumber&#x60;: número a portar - &#x60;documentType&#x60;: tipo de documento del titular actual de
     * la línea. Si es el valor informado es CIF: - &#x60;corporateName&#x60;: obligatorio, nombre de la Empresa Si el valor informado es Pasaporte: -
     * &#x60;nationality&#x60;: obligatorio, nacionalidad - &#x60;docid&#x60;: número de documento del titular actual de la línea - &#x60;name&#x60;:
     * nombre del titular actual de la línea - &#x60;surname&#x60;: apellido del titular actual de la línea - &#x60;iccid_donante&#x60;: solo en caso
     * de portabilidad prepago, recoge el dato del iccid actual de la línea prepago a portar. - &#x60;portabilityDate&#x60; : fecha en la que se
     * quiere ejecutar la portabilidad, formato YYYY-MM-DD
     * 
     * @param body
     *            Alta de Elementos de Orden del Cliente Residencial (required)
     * @param id
     *            ID de Cliente Residencial (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call addOrderItemAsync(NewLineRequest body, String id, final ApiCallback<Void> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = addOrderItemValidateBeforeCall(body, id, progressListener, progressRequestListener);
        apiClient.executeAsync(call, callback);
        return call;
    }

    /**
     * Build call for getAccCases
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getAccCasesCall(String id, BigDecimal rowsPerPage, BigDecimal actualPage, LocalDate iniDate, LocalDate endDate,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/accounts/{id}/cases".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call getAccCasesValidateBeforeCall(String id, BigDecimal rowsPerPage, BigDecimal actualPage, LocalDate iniDate,
            LocalDate endDate, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getAccCases(Async)");
        }
        // verify the required parameter 'rowsPerPage' is set
        if (rowsPerPage == null) {
            throw new ApiException("Missing the required parameter 'rowsPerPage' when calling getAccCases(Async)");
        }
        // verify the required parameter 'actualPage' is set
        if (actualPage == null) {
            throw new ApiException("Missing the required parameter 'actualPage' when calling getAccCases(Async)");
        }

        com.squareup.okhttp.Call call = getAccCasesCall(id, rowsPerPage, actualPage, iniDate, endDate, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta casos de un cliente residencial ## **Funcionalidad** Consulta información de casos de un cliente residencial &lt;br&gt; ##
     * **Parámetros** Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * path - Usada junto con la el path
     * template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la ruta base de la API. Por
     * ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se añaden a la URL. Por ejemplo, en /items?id&#x3D;###,
     * el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo | Requerido |
     * Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si | Id de
     * cliente residencial | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @return CasesResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public CasesResponse getAccCases(String id, BigDecimal rowsPerPage, BigDecimal actualPage, LocalDate iniDate, LocalDate endDate)
            throws ApiException {
        ApiResponse<CasesResponse> resp = getAccCasesWithHttpInfo(id, rowsPerPage, actualPage, iniDate, endDate);
        return resp.getData();
    }

    /**
     * Consulta casos de un cliente residencial ## **Funcionalidad** Consulta información de casos de un cliente residencial &lt;br&gt; ##
     * **Parámetros** Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * path - Usada junto con la el path
     * template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la ruta base de la API. Por
     * ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se añaden a la URL. Por ejemplo, en /items?id&#x3D;###,
     * el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo | Requerido |
     * Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si | Id de
     * cliente residencial | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @return ApiResponse&lt;CasesResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<CasesResponse> getAccCasesWithHttpInfo(String id, BigDecimal rowsPerPage, BigDecimal actualPage, LocalDate iniDate,
            LocalDate endDate) throws ApiException {
        com.squareup.okhttp.Call call = getAccCasesValidateBeforeCall(id, rowsPerPage, actualPage, iniDate, endDate, null, null);
        Type localVarReturnType = new TypeToken<CasesResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta casos de un cliente residencial (asynchronously) ## **Funcionalidad** Consulta información de casos de un cliente residencial
     * &lt;br&gt; ## **Parámetros** Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * path - Usada junto con
     * la el path template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la ruta base de la
     * API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se añaden a la URL. Por ejemplo, en
     * /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo |
     * Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si |
     * Id de cliente residencial | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getAccCasesAsync(String id, BigDecimal rowsPerPage, BigDecimal actualPage, LocalDate iniDate, LocalDate endDate,
            final ApiCallback<CasesResponse> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getAccCasesValidateBeforeCall(id, rowsPerPage, actualPage, iniDate, endDate, progressListener,
                progressRequestListener);
        Type localVarReturnType = new TypeToken<CasesResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getAccountById
     * 
     * @param id
     *            Id de Cliente (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getAccountByIdCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/accounts/{id}".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call getAccountByIdValidateBeforeCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getAccountById(Async)");
        }

        com.squareup.okhttp.Call call = getAccountByIdCall(id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta cliente residencial único ## **Funcionalidad** Recupera información de un cliente residencial unico mediante id del mismo. El cliente
     * debe pertenecer a la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción
     * |-----|-----|-----|----- |id| path | Si |Id de cliente residencial &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente (Id de 18 caracteres) (required)
     * @return AccountRow
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public AccountRow getAccountById(String id) throws ApiException {
        ApiResponse<AccountRow> resp = getAccountByIdWithHttpInfo(id);
        return resp.getData();
    }

    /**
     * Consulta cliente residencial único ## **Funcionalidad** Recupera información de un cliente residencial unico mediante id del mismo. El cliente
     * debe pertenecer a la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción
     * |-----|-----|-----|----- |id| path | Si |Id de cliente residencial &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;AccountRow&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<AccountRow> getAccountByIdWithHttpInfo(String id) throws ApiException {
        com.squareup.okhttp.Call call = getAccountByIdValidateBeforeCall(id, null, null);
        Type localVarReturnType = new TypeToken<AccountRow>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta cliente residencial único (asynchronously) ## **Funcionalidad** Recupera información de un cliente residencial unico mediante id del
     * mismo. El cliente debe pertenecer a la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido |
     * Descripción |-----|-----|-----|----- |id| path | Si |Id de cliente residencial &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getAccountByIdAsync(String id, final ApiCallback<AccountRow> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getAccountByIdValidateBeforeCall(id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<AccountRow>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getAccountFC
     * 
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getAccountFCCall(final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/accounts/fav-code";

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
    private com.squareup.okhttp.Call getAccountFCValidateBeforeCall(final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {

        com.squareup.okhttp.Call call = getAccountFCCall(progressListener, progressRequestListener);
        return call;

    }

    /**
     * Recupera clientes del Cableoperador ## **Funcionalidad** Recupera el listado de direcciones de facturación asociadas al cableoperador
     * &lt;br&gt; ##
     * 
     * @return BillingAccountResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public BillingAccountResponse getAccountFC() throws ApiException {
        ApiResponse<BillingAccountResponse> resp = getAccountFCWithHttpInfo();
        return resp.getData();
    }

    /**
     * Recupera clientes del Cableoperador ## **Funcionalidad** Recupera el listado de direcciones de facturación asociadas al cableoperador
     * &lt;br&gt; ##
     * 
     * @return ApiResponse&lt;BillingAccountResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<BillingAccountResponse> getAccountFCWithHttpInfo() throws ApiException {
        com.squareup.okhttp.Call call = getAccountFCValidateBeforeCall(null, null);
        Type localVarReturnType = new TypeToken<BillingAccountResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Recupera clientes del Cableoperador (asynchronously) ## **Funcionalidad** Recupera el listado de direcciones de facturación asociadas al
     * cableoperador &lt;br&gt; ##
     * 
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getAccountFCAsync(final ApiCallback<BillingAccountResponse> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getAccountFCValidateBeforeCall(progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<BillingAccountResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getAccountInvoices
     * 
     * @param id
     *            Id de Cableoperador (required)
     * @param month
     *            Mes de ciclo de facturación (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getAccountInvoicesCall(String id, BigDecimal month, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/accounts/{id}/invoices".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        if (month != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("month", month));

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
    private com.squareup.okhttp.Call getAccountInvoicesValidateBeforeCall(String id, BigDecimal month,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getAccountInvoices(Async)");
        }
        // verify the required parameter 'month' is set
        if (month == null) {
            throw new ApiException("Missing the required parameter 'month' when calling getAccountInvoices(Async)");
        }

        com.squareup.okhttp.Call call = getAccountInvoicesCall(id, month, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta facturas de cliente cableoperador ## **Funcionalidad** Consulta facturas de un Cableoperador mendiante id de cuenta &lt;br&gt; ##
     * **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de Cableoperador | month | query | Si
     * | Mes de ciclo de facturación, el mes no puede ser anterior a 6 meses desde la fecha actual. &lt;br&gt;
     * 
     * @param id
     *            Id de Cableoperador (required)
     * @param month
     *            Mes de ciclo de facturación (required)
     * @return AccountInvoices
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public AccountInvoices getAccountInvoices(String id, BigDecimal month) throws ApiException {
        ApiResponse<AccountInvoices> resp = getAccountInvoicesWithHttpInfo(id, month);
        return resp.getData();
    }

    /**
     * Consulta facturas de cliente cableoperador ## **Funcionalidad** Consulta facturas de un Cableoperador mendiante id de cuenta &lt;br&gt; ##
     * **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de Cableoperador | month | query | Si
     * | Mes de ciclo de facturación, el mes no puede ser anterior a 6 meses desde la fecha actual. &lt;br&gt;
     * 
     * @param id
     *            Id de Cableoperador (required)
     * @param month
     *            Mes de ciclo de facturación (required)
     * @return ApiResponse&lt;AccountInvoices&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<AccountInvoices> getAccountInvoicesWithHttpInfo(String id, BigDecimal month) throws ApiException {
        com.squareup.okhttp.Call call = getAccountInvoicesValidateBeforeCall(id, month, null, null);
        Type localVarReturnType = new TypeToken<AccountInvoices>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta facturas de cliente cableoperador (asynchronously) ## **Funcionalidad** Consulta facturas de un Cableoperador mendiante id de cuenta
     * &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de Cableoperador |
     * month | query | Si | Mes de ciclo de facturación, el mes no puede ser anterior a 6 meses desde la fecha actual. &lt;br&gt;
     * 
     * @param id
     *            Id de Cableoperador (required)
     * @param month
     *            Mes de ciclo de facturación (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getAccountInvoicesAsync(String id, BigDecimal month, final ApiCallback<AccountInvoices> callback)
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

        com.squareup.okhttp.Call call = getAccountInvoicesValidateBeforeCall(id, month, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<AccountInvoices>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getAccountList
     * 
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param documentNumber
     *            Documento de identificación personal (optional)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getAccountListCall(BigDecimal rowsPerPage, BigDecimal actualPage, String documentNumber,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v2/accounts";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        if (documentNumber != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("documentNumber", documentNumber));
        if (rowsPerPage != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("rowsPerPage", rowsPerPage));
        if (actualPage != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("actualPage", actualPage));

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
    private com.squareup.okhttp.Call getAccountListValidateBeforeCall(BigDecimal rowsPerPage, BigDecimal actualPage, String documentNumber,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'rowsPerPage' is set
        if (rowsPerPage == null) {
            throw new ApiException("Missing the required parameter 'rowsPerPage' when calling getAccountList(Async)");
        }
        // verify the required parameter 'actualPage' is set
        if (actualPage == null) {
            throw new ApiException("Missing the required parameter 'actualPage' when calling getAccountList(Async)");
        }

        com.squareup.okhttp.Call call = getAccountListCall(rowsPerPage, actualPage, documentNumber, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Recupera clientes del Cableoperador ## **Funcionalidad** Recupera listado de clientes residenciales asociados al Cableoperador &lt;br&gt; ##
     * **Paginación** Configuración de paginación de la consulta y filtro. Parámetros: ## | Parámetro| Descripción |-----|----- |documentNumber|
     * Número de documento identificativo |rowsPerPage| Número de registros por pagina que se quiere recuperar en cada consulta |actualPage| Número de
     * pagina en la que se quiere posicionar &lt;br&gt;
     * 
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param documentNumber
     *            Documento de identificación personal (optional)
     * @return AccountsResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public AccountsResponse getAccountList(BigDecimal rowsPerPage, BigDecimal actualPage, String documentNumber) throws ApiException {
        ApiResponse<AccountsResponse> resp = getAccountListWithHttpInfo(rowsPerPage, actualPage, documentNumber);
        return resp.getData();
    }

    /**
     * Recupera clientes del Cableoperador ## **Funcionalidad** Recupera listado de clientes residenciales asociados al Cableoperador &lt;br&gt; ##
     * **Paginación** Configuración de paginación de la consulta y filtro. Parámetros: ## | Parámetro| Descripción |-----|----- |documentNumber|
     * Número de documento identificativo |rowsPerPage| Número de registros por pagina que se quiere recuperar en cada consulta |actualPage| Número de
     * pagina en la que se quiere posicionar &lt;br&gt;
     * 
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param documentNumber
     *            Documento de identificación personal (optional)
     * @return ApiResponse&lt;AccountsResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<AccountsResponse> getAccountListWithHttpInfo(BigDecimal rowsPerPage, BigDecimal actualPage, String documentNumber)
            throws ApiException {
        com.squareup.okhttp.Call call = getAccountListValidateBeforeCall(rowsPerPage, actualPage, documentNumber, null, null);
        Type localVarReturnType = new TypeToken<AccountsResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Recupera clientes del Cableoperador (asynchronously) ## **Funcionalidad** Recupera listado de clientes residenciales asociados al Cableoperador
     * &lt;br&gt; ## **Paginación** Configuración de paginación de la consulta y filtro. Parámetros: ## | Parámetro| Descripción |-----|-----
     * |documentNumber| Número de documento identificativo |rowsPerPage| Número de registros por pagina que se quiere recuperar en cada consulta
     * |actualPage| Número de pagina en la que se quiere posicionar &lt;br&gt;
     * 
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param documentNumber
     *            Documento de identificación personal (optional)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getAccountListAsync(BigDecimal rowsPerPage, BigDecimal actualPage, String documentNumber,
            final ApiCallback<AccountsResponse> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getAccountListValidateBeforeCall(rowsPerPage, actualPage, documentNumber, progressListener,
                progressRequestListener);
        Type localVarReturnType = new TypeToken<AccountsResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getAssetHierarchy
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param phone
     *            Teléfono (optional)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param status
     *            Estado de los activos (optional)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getAssetHierarchyCall(String id, BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
            LocalDate endDate, String status, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/accounts/{id}/assets".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        if (rowsPerPage != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("rowsPerPage", rowsPerPage));
        if (actualPage != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("actualPage", actualPage));
        if (phone != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("phone", phone));
        if (iniDate != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("iniDate", iniDate));
        if (endDate != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("endDate", endDate));
        if (status != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("status", status));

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
    private com.squareup.okhttp.Call getAssetHierarchyValidateBeforeCall(String id, BigDecimal rowsPerPage, BigDecimal actualPage, String phone,
            LocalDate iniDate, LocalDate endDate, String status, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getAssetHierarchy(Async)");
        }
        // verify the required parameter 'rowsPerPage' is set
        if (rowsPerPage == null) {
            throw new ApiException("Missing the required parameter 'rowsPerPage' when calling getAssetHierarchy(Async)");
        }
        // verify the required parameter 'actualPage' is set
        if (actualPage == null) {
            throw new ApiException("Missing the required parameter 'actualPage' when calling getAssetHierarchy(Async)");
        }

        com.squareup.okhttp.Call call = getAssetHierarchyCall(id, rowsPerPage, actualPage, phone, iniDate, endDate, status, progressListener,
                progressRequestListener);
        return call;

    }

    /**
     * Consulta servicios contratados de un cliente residencial ## **Funcionalidad** Consulta información de servicios contratados de un cliente
     * residencial &lt;br&gt; ## **Parámetros** Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * path -
     * Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la
     * ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se añaden a la URL. Por ejemplo,
     * en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo
     * | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si
     * | Id de cliente residencial | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina | phone |
     * query | No | Teléfono por el que se desea filtrar | iniDate | query | No | Fecha de inicio del intervalo | endDate | query | No | Fecha de fin
     * del intervalo | status | query | No | Estado del activo &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param phone
     *            Teléfono (optional)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param status
     *            Estado de los activos (optional)
     * @return AssetsResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public AssetsResponse getAssetHierarchy(String id, BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
            LocalDate endDate, String status) throws ApiException {
        ApiResponse<AssetsResponse> resp = getAssetHierarchyWithHttpInfo(id, rowsPerPage, actualPage, phone, iniDate, endDate, status);
        return resp.getData();
    }

    /**
     * Consulta servicios contratados de un cliente residencial ## **Funcionalidad** Consulta información de servicios contratados de un cliente
     * residencial &lt;br&gt; ## **Parámetros** Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * path -
     * Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la
     * ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se añaden a la URL. Por ejemplo,
     * en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo
     * | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si
     * | Id de cliente residencial | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina | phone |
     * query | No | Teléfono por el que se desea filtrar | iniDate | query | No | Fecha de inicio del intervalo | endDate | query | No | Fecha de fin
     * del intervalo | status | query | No | Estado del activo &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param phone
     *            Teléfono (optional)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param status
     *            Estado de los activos (optional)
     * @return ApiResponse&lt;AssetsResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<AssetsResponse> getAssetHierarchyWithHttpInfo(String id, BigDecimal rowsPerPage, BigDecimal actualPage, String phone,
            LocalDate iniDate, LocalDate endDate, String status) throws ApiException {
        com.squareup.okhttp.Call call = getAssetHierarchyValidateBeforeCall(id, rowsPerPage, actualPage, phone, iniDate, endDate, status, null, null);
        Type localVarReturnType = new TypeToken<AssetsResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta servicios contratados de un cliente residencial (asynchronously) ## **Funcionalidad** Consulta información de servicios contratados de
     * un cliente residencial &lt;br&gt; ## **Parámetros** Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: *
     * path - Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host
     * o la ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se añaden a la URL. Por
     * ejemplo, en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## |
     * Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- |
     * | id | path | Si | Id de cliente residencial | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de
     * pagina | phone | query | No | Teléfono por el que se desea filtrar | iniDate | query | No | Fecha de inicio del intervalo | endDate | query |
     * No | Fecha de fin del intervalo | status | query | No | Estado del activo &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param phone
     *            Teléfono (optional)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param status
     *            Estado de los activos (optional)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getAssetHierarchyAsync(String id, BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
            LocalDate endDate, String status, final ApiCallback<AssetsResponse> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getAssetHierarchyValidateBeforeCall(id, rowsPerPage, actualPage, phone, iniDate, endDate, status,
                progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<AssetsResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getConsumptionLimit
     * 
     * @param id
     *            Id de Cuenta (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getConsumptionLimitCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/accounts/{id}/consumption-limit".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call getConsumptionLimitValidateBeforeCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getConsumptionLimit(Async)");
        }

        com.squareup.okhttp.Call call = getConsumptionLimitCall(id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta de límite de consumo de activos para un id de cuenta ## **Funcionalidad** Consulta límites de consumo de activos de un Id de cuenta
     * &lt;br&gt; ## Descripción de códigos de retorno: - **OK** - Operación realizada correctamente - **ERROR-000** - Error interno - **ERROR-001** -
     * El cliente no existe - **ERROR-002** - Faltan parámetros de entrada - **ERROR-003** - Formato incorrecto en parámetros de entrada -
     * **ERROR-004** - El cliente no tiene Msisdn activos para los parámetros de entrada **Parámetros** Información necesaria. Parámetros: * path -
     * Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la
     * ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId.&lt;br&gt; [Parameter
     * Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de cuenta &lt;br&gt;
     * 
     * @param id
     *            Id de Cuenta (Id de 18 caracteres) (required)
     * @return AssetsCLResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public AssetsCLResponse getConsumptionLimit(String id) throws ApiException {
        ApiResponse<AssetsCLResponse> resp = getConsumptionLimitWithHttpInfo(id);
        return resp.getData();
    }

    /**
     * Consulta de límite de consumo de activos para un id de cuenta ## **Funcionalidad** Consulta límites de consumo de activos de un Id de cuenta
     * &lt;br&gt; ## Descripción de códigos de retorno: - **OK** - Operación realizada correctamente - **ERROR-000** - Error interno - **ERROR-001** -
     * El cliente no existe - **ERROR-002** - Faltan parámetros de entrada - **ERROR-003** - Formato incorrecto en parámetros de entrada -
     * **ERROR-004** - El cliente no tiene Msisdn activos para los parámetros de entrada **Parámetros** Información necesaria. Parámetros: * path -
     * Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la
     * ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId.&lt;br&gt; [Parameter
     * Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de cuenta &lt;br&gt;
     * 
     * @param id
     *            Id de Cuenta (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;AssetsCLResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<AssetsCLResponse> getConsumptionLimitWithHttpInfo(String id) throws ApiException {
        com.squareup.okhttp.Call call = getConsumptionLimitValidateBeforeCall(id, null, null);
        Type localVarReturnType = new TypeToken<AssetsCLResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta de límite de consumo de activos para un id de cuenta (asynchronously) ## **Funcionalidad** Consulta límites de consumo de activos de
     * un Id de cuenta &lt;br&gt; ## Descripción de códigos de retorno: - **OK** - Operación realizada correctamente - **ERROR-000** - Error interno -
     * **ERROR-001** - El cliente no existe - **ERROR-002** - Faltan parámetros de entrada - **ERROR-003** - Formato incorrecto en parámetros de
     * entrada - **ERROR-004** - El cliente no tiene Msisdn activos para los parámetros de entrada **Parámetros** Información necesaria. Parámetros: *
     * path - Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host
     * o la ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId.&lt;br&gt; [Parameter
     * Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de cuenta &lt;br&gt;
     * 
     * @param id
     *            Id de Cuenta (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getConsumptionLimitAsync(String id, final ApiCallback<AssetsCLResponse> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getConsumptionLimitValidateBeforeCall(id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<AssetsCLResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getOrderHierarchy
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param phone
     *            Teléfono (optional)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getOrderHierarchyCall(String id, BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
            LocalDate endDate, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/accounts/{id}/order-items".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        if (rowsPerPage != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("rowsPerPage", rowsPerPage));
        if (actualPage != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("actualPage", actualPage));
        if (phone != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("phone", phone));
        if (iniDate != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("iniDate", iniDate));
        if (endDate != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("endDate", endDate));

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
    private com.squareup.okhttp.Call getOrderHierarchyValidateBeforeCall(String id, BigDecimal rowsPerPage, BigDecimal actualPage, String phone,
            LocalDate iniDate, LocalDate endDate, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getOrderHierarchy(Async)");
        }
        // verify the required parameter 'rowsPerPage' is set
        if (rowsPerPage == null) {
            throw new ApiException("Missing the required parameter 'rowsPerPage' when calling getOrderHierarchy(Async)");
        }
        // verify the required parameter 'actualPage' is set
        if (actualPage == null) {
            throw new ApiException("Missing the required parameter 'actualPage' when calling getOrderHierarchy(Async)");
        }

        com.squareup.okhttp.Call call = getOrderHierarchyCall(id, rowsPerPage, actualPage, phone, iniDate, endDate, progressListener,
                progressRequestListener);
        return call;

    }

    /**
     * Consulta ordenes de un cliente residencial ## **Funcionalidad** Consulta información de ordenes de un cliente residencial &lt;br&gt; ##
     * **Parámetros** Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * path - Usada junto con la el path
     * template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la ruta base de la API. Por
     * ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se añaden a la URL. Por ejemplo, en /items?id&#x3D;###,
     * el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo | Requerido |
     * Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si | Id de
     * cliente residencial | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina | phone | query |
     * No | Teléfono por el que se desea filtrar | iniDate | query | No | Fecha de inicio del intervalo | endDate | query | No | Fecha de fin del
     * intervalo &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param phone
     *            Teléfono (optional)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @return OrdersResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public OrdersResponse getOrderHierarchy(String id, BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
            LocalDate endDate) throws ApiException {
        try {
            ApiResponse<OrdersResponse> resp = getOrderHierarchyWithHttpInfo(id, rowsPerPage, actualPage, phone, iniDate, endDate);
            return resp.getData();
        } catch (ApiException e) {
            /*
             * Másmóvil tiene un problema con ciertos clientes que al consultar las órdenes del cliente devuelve el siguiente error, en este caso
             * indicamos devolvemos una respuesta vacía.
             */
            if (e.getCode() == 500 && e.getMessage() != null && e.getResponseBody().contains("Attempt to de-reference a null object")) {
                return new OrdersResponse();
            }

            throw e;
        }
    }

    /**
     * Consulta ordenes de un cliente residencial ## **Funcionalidad** Consulta información de ordenes de un cliente residencial &lt;br&gt; ##
     * **Parámetros** Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * path - Usada junto con la el path
     * template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la ruta base de la API. Por
     * ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se añaden a la URL. Por ejemplo, en /items?id&#x3D;###,
     * el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo | Requerido |
     * Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si | Id de
     * cliente residencial | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina | phone | query |
     * No | Teléfono por el que se desea filtrar | iniDate | query | No | Fecha de inicio del intervalo | endDate | query | No | Fecha de fin del
     * intervalo &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param phone
     *            Teléfono (optional)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @return ApiResponse&lt;OrdersResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<OrdersResponse> getOrderHierarchyWithHttpInfo(String id, BigDecimal rowsPerPage, BigDecimal actualPage, String phone,
            LocalDate iniDate, LocalDate endDate) throws ApiException {
        com.squareup.okhttp.Call call = getOrderHierarchyValidateBeforeCall(id, rowsPerPage, actualPage, phone, iniDate, endDate, null, null);
        Type localVarReturnType = new TypeToken<OrdersResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta ordenes de un cliente residencial (asynchronously) ## **Funcionalidad** Consulta información de ordenes de un cliente residencial
     * &lt;br&gt; ## **Parámetros** Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * path - Usada junto con
     * la el path template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la ruta base de la
     * API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se añaden a la URL. Por ejemplo, en
     * /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo |
     * Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si |
     * Id de cliente residencial | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina | phone |
     * query | No | Teléfono por el que se desea filtrar | iniDate | query | No | Fecha de inicio del intervalo | endDate | query | No | Fecha de fin
     * del intervalo &lt;br&gt;
     * 
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param rowsPerPage
     *            Filas por Pagina (required)
     * @param actualPage
     *            Pagina actual (required)
     * @param phone
     *            Teléfono (optional)
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getOrderHierarchyAsync(String id, BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
            LocalDate endDate, final ApiCallback<OrdersResponse> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getOrderHierarchyValidateBeforeCall(id, rowsPerPage, actualPage, phone, iniDate, endDate, progressListener,
                progressRequestListener);
        Type localVarReturnType = new TypeToken<OrdersResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for modifyConsumptionLimit
     * 
     * @param body
     *            Body de modificación de límite de consumo de activos de una cuenta (required)
     * @param id
     *            Id de Cuenta (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call modifyConsumptionLimitCall(NewLimitRequest body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/accounts/{id}/consumption-limit".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call modifyConsumptionLimitValidateBeforeCall(NewLimitRequest body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling modifyConsumptionLimit(Async)");
        }
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling modifyConsumptionLimit(Async)");
        }

        com.squareup.okhttp.Call call = modifyConsumptionLimitCall(body, id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Modificación de límite de consumo de activos para un id de cuenta ## **Funcionalidad** Modificación límites de consumo de activos de una
     * cuenta, información relevante: - &#x60;flagLineasCliente:&#x60; Flag que indica si los cambios a realizar son a nivel de línea (valor ‘L’) o de
     * cliente (calor ‘C’). - &#x60;listaMSISDN:&#x60; Lista de acciones a realizar. En caso de que el campo flagLineasCliente tenga valor ‘C’ esta
     * lista solo contendrá un elemento. - &#x60;flagReactivacionAuto:&#x60; Indica si la línea debe desbloquearse automáticamente el día 1 del mes
     * siguiente. **Si deshabilitas la Reactivación, cuando el cliente llegue al límite de consumo establecido fuera de bono, y se hayan bloqueado los
     * Servicios de Red Salientes, no se reactivarán automáticamente al inicio del nuevo ciclo/mes, y permanecerán bloqueados hasta que se reactiven
     * manualmente. Para que los Servicios de Red Salientes se reactiven automáticamente al inicio del nuevo ciclo, debes dejar marcada la
     * Reactivación.** - &#x60;flagBloqueoAuto:&#x60; Indica si la línea debe bloquearse al superar el límite o no. **Si deshabilitas el Bloqueo,
     * cuando el consumo fuera de bono de la línea llegue al límite establecido, no se bloquearán los Servicios de Red Salientes y el cliente podrá
     * seguir consumiendo fuera de bono con normalidad. Para que se bloqueen los Servicios de Red Salientes una vez el consumo fuera de bono llega al
     * límite establecido, debes dejar marcada la opción Bloqueo.** &lt;br&gt; ## Descripción de códigos de retorno: - **OK** - Operación realizada
     * correctamente - **PARCIAL** - Operación ejecutada con errores - **ERROR-000** - Error interno - **ERROR-001** - El cliente no existe -
     * **ERROR-002** - Faltan parámetros de entrada - **ERROR-003** - Formato incorrecto en parámetros de entrada - **ERROR-004** - El cliente no
     * tiene Msisdn activos para los parámetros de entrada **Parámetros** Información necesaria. Parámetros: * path - Usada junto con la el path
     * template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la ruta base de la API. Por
     * ejemplo, en /items/{itemId}, el parámetro de ruta es itemId.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro
     * | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id |
     * path | Si | Id de cuenta | newLimit | body | Si | Listado nuevos límites: | - flagLineasCliente | | | L (Línea) o C (Cuenta) | - listaMSISDN |
     * | | Lista de acciones a realizar | · id | | | Id de activo, solo si flag es L | · MSISDN | | | Num. teléfono, solo si flag es L | · action | |
     * | A - ampliar, M - modificar límite | · newLimit | | | Nuevo límite | · flagReactivacionAuto| | | true/false | · flagBloqueoAuto| | |
     * true/false &lt;br&gt;
     * 
     * @param body
     *            Body de modificación de límite de consumo de activos de una cuenta (required)
     * @param id
     *            Id de Cuenta (Id de 18 caracteres) (required)
     * @return AssetsMLResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public AssetsMLResponse modifyConsumptionLimit(NewLimitRequest body, String id) throws ApiException {
        ApiResponse<AssetsMLResponse> resp = modifyConsumptionLimitWithHttpInfo(body, id);
        return resp.getData();
    }

    /**
     * Modificación de límite de consumo de activos para un id de cuenta ## **Funcionalidad** Modificación límites de consumo de activos de una
     * cuenta, información relevante: - &#x60;flagLineasCliente:&#x60; Flag que indica si los cambios a realizar son a nivel de línea (valor ‘L’) o de
     * cliente (calor ‘C’). - &#x60;listaMSISDN:&#x60; Lista de acciones a realizar. En caso de que el campo flagLineasCliente tenga valor ‘C’ esta
     * lista solo contendrá un elemento. - &#x60;flagReactivacionAuto:&#x60; Indica si la línea debe desbloquearse automáticamente el día 1 del mes
     * siguiente. **Si deshabilitas la Reactivación, cuando el cliente llegue al límite de consumo establecido fuera de bono, y se hayan bloqueado los
     * Servicios de Red Salientes, no se reactivarán automáticamente al inicio del nuevo ciclo/mes, y permanecerán bloqueados hasta que se reactiven
     * manualmente. Para que los Servicios de Red Salientes se reactiven automáticamente al inicio del nuevo ciclo, debes dejar marcada la
     * Reactivación.** - &#x60;flagBloqueoAuto:&#x60; Indica si la línea debe bloquearse al superar el límite o no. **Si deshabilitas el Bloqueo,
     * cuando el consumo fuera de bono de la línea llegue al límite establecido, no se bloquearán los Servicios de Red Salientes y el cliente podrá
     * seguir consumiendo fuera de bono con normalidad. Para que se bloqueen los Servicios de Red Salientes una vez el consumo fuera de bono llega al
     * límite establecido, debes dejar marcada la opción Bloqueo.** &lt;br&gt; ## Descripción de códigos de retorno: - **OK** - Operación realizada
     * correctamente - **PARCIAL** - Operación ejecutada con errores - **ERROR-000** - Error interno - **ERROR-001** - El cliente no existe -
     * **ERROR-002** - Faltan parámetros de entrada - **ERROR-003** - Formato incorrecto en parámetros de entrada - **ERROR-004** - El cliente no
     * tiene Msisdn activos para los parámetros de entrada **Parámetros** Información necesaria. Parámetros: * path - Usada junto con la el path
     * template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la ruta base de la API. Por
     * ejemplo, en /items/{itemId}, el parámetro de ruta es itemId.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro
     * | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id |
     * path | Si | Id de cuenta | newLimit | body | Si | Listado nuevos límites: | - flagLineasCliente | | | L (Línea) o C (Cuenta) | - listaMSISDN |
     * | | Lista de acciones a realizar | · id | | | Id de activo, solo si flag es L | · MSISDN | | | Num. teléfono, solo si flag es L | · action | |
     * | A - ampliar, M - modificar límite | · newLimit | | | Nuevo límite | · flagReactivacionAuto| | | true/false | · flagBloqueoAuto| | |
     * true/false &lt;br&gt;
     * 
     * @param body
     *            Body de modificación de límite de consumo de activos de una cuenta (required)
     * @param id
     *            Id de Cuenta (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;AssetsMLResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<AssetsMLResponse> modifyConsumptionLimitWithHttpInfo(NewLimitRequest body, String id) throws ApiException {
        com.squareup.okhttp.Call call = modifyConsumptionLimitValidateBeforeCall(body, id, null, null);
        Type localVarReturnType = new TypeToken<AssetsMLResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Modificación de límite de consumo de activos para un id de cuenta (asynchronously) ## **Funcionalidad** Modificación límites de consumo de
     * activos de una cuenta, información relevante: - &#x60;flagLineasCliente:&#x60; Flag que indica si los cambios a realizar son a nivel de línea
     * (valor ‘L’) o de cliente (calor ‘C’). - &#x60;listaMSISDN:&#x60; Lista de acciones a realizar. En caso de que el campo flagLineasCliente tenga
     * valor ‘C’ esta lista solo contendrá un elemento. - &#x60;flagReactivacionAuto:&#x60; Indica si la línea debe desbloquearse automáticamente el
     * día 1 del mes siguiente. **Si deshabilitas la Reactivación, cuando el cliente llegue al límite de consumo establecido fuera de bono, y se hayan
     * bloqueado los Servicios de Red Salientes, no se reactivarán automáticamente al inicio del nuevo ciclo/mes, y permanecerán bloqueados hasta que
     * se reactiven manualmente. Para que los Servicios de Red Salientes se reactiven automáticamente al inicio del nuevo ciclo, debes dejar marcada
     * la Reactivación.** - &#x60;flagBloqueoAuto:&#x60; Indica si la línea debe bloquearse al superar el límite o no. **Si deshabilitas el Bloqueo,
     * cuando el consumo fuera de bono de la línea llegue al límite establecido, no se bloquearán los Servicios de Red Salientes y el cliente podrá
     * seguir consumiendo fuera de bono con normalidad. Para que se bloqueen los Servicios de Red Salientes una vez el consumo fuera de bono llega al
     * límite establecido, debes dejar marcada la opción Bloqueo.** &lt;br&gt; ## Descripción de códigos de retorno: - **OK** - Operación realizada
     * correctamente - **PARCIAL** - Operación ejecutada con errores - **ERROR-000** - Error interno - **ERROR-001** - El cliente no existe -
     * **ERROR-002** - Faltan parámetros de entrada - **ERROR-003** - Formato incorrecto en parámetros de entrada - **ERROR-004** - El cliente no
     * tiene Msisdn activos para los parámetros de entrada **Parámetros** Información necesaria. Parámetros: * path - Usada junto con la el path
     * template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host o la ruta base de la API. Por
     * ejemplo, en /items/{itemId}, el parámetro de ruta es itemId.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro
     * | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id |
     * path | Si | Id de cuenta | newLimit | body | Si | Listado nuevos límites: | - flagLineasCliente | | | L (Línea) o C (Cuenta) | - listaMSISDN |
     * | | Lista de acciones a realizar | · id | | | Id de activo, solo si flag es L | · MSISDN | | | Num. teléfono, solo si flag es L | · action | |
     * | A - ampliar, M - modificar límite | · newLimit | | | Nuevo límite | · flagReactivacionAuto| | | true/false | · flagBloqueoAuto| | |
     * true/false &lt;br&gt;
     * 
     * @param body
     *            Body de modificación de límite de consumo de activos de una cuenta (required)
     * @param id
     *            Id de Cuenta (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call modifyConsumptionLimitAsync(NewLimitRequest body, String id, final ApiCallback<AssetsMLResponse> callback)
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

        com.squareup.okhttp.Call call = modifyConsumptionLimitValidateBeforeCall(body, id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<AssetsMLResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for portOut
     * 
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param status
     *            Estado de la petición: &lt;br&gt; * Solicitada&lt;br&gt; * Confirmada,incluye los valores Aceptada Confirmada, Rechazada Confirmada
     *            y Confirmada punto de no retorno.&lt;br&gt; * No_Confirmada, incluye los valores Aceptada Sin Confirmación y Rechazada Sin
     *            Confirmación.&lt;br&gt; * Cancelada (optional)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call portOutCall(LocalDate iniDate, LocalDate endDate, String status,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/accounts/port-out";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        if (iniDate != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("iniDate", iniDate));
        if (endDate != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("endDate", endDate));
        if (status != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("status", status));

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
    private com.squareup.okhttp.Call portOutValidateBeforeCall(LocalDate iniDate, LocalDate endDate, String status,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {

        com.squareup.okhttp.Call call = portOutCall(iniDate, endDate, status, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta solicitudes de portabilidad saliente ## **Funcionalidad** Recupera el información de solicitudes de portabilidad saliente del
     * Cableoperador &lt;br&gt; ## **Parámetros** Filtros de la consulta. Parámetros: * query - Parámetros que se añaden a la URL. Por ejemplo, en
     * /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo |
     * Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | iniDate | query
     * | No | Fecha de inicio del intervalo | endDate | query | No | Fecha de fin del intervalo | status | query | No | Estado de la solicitud
     * &lt;br&gt;
     * 
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param status
     *            Estado de la petición: &lt;br&gt; * Solicitada&lt;br&gt; * Confirmada,incluye los valores Aceptada Confirmada, Rechazada Confirmada
     *            y Confirmada punto de no retorno.&lt;br&gt; * No_Confirmada, incluye los valores Aceptada Sin Confirmación y Rechazada Sin
     *            Confirmación.&lt;br&gt; * Cancelada (optional)
     * @return PortOutResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public PortOutResponse portOut(LocalDate iniDate, LocalDate endDate, String status) throws ApiException {
        ApiResponse<PortOutResponse> resp = portOutWithHttpInfo(iniDate, endDate, status);
        return resp.getData();
    }

    /**
     * Consulta solicitudes de portabilidad saliente ## **Funcionalidad** Recupera el información de solicitudes de portabilidad saliente del
     * Cableoperador &lt;br&gt; ## **Parámetros** Filtros de la consulta. Parámetros: * query - Parámetros que se añaden a la URL. Por ejemplo, en
     * /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo |
     * Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | iniDate | query
     * | No | Fecha de inicio del intervalo | endDate | query | No | Fecha de fin del intervalo | status | query | No | Estado de la solicitud
     * &lt;br&gt;
     * 
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param status
     *            Estado de la petición: &lt;br&gt; * Solicitada&lt;br&gt; * Confirmada,incluye los valores Aceptada Confirmada, Rechazada Confirmada
     *            y Confirmada punto de no retorno.&lt;br&gt; * No_Confirmada, incluye los valores Aceptada Sin Confirmación y Rechazada Sin
     *            Confirmación.&lt;br&gt; * Cancelada (optional)
     * @return ApiResponse&lt;PortOutResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<PortOutResponse> portOutWithHttpInfo(LocalDate iniDate, LocalDate endDate, String status) throws ApiException {
        com.squareup.okhttp.Call call = portOutValidateBeforeCall(iniDate, endDate, status, null, null);
        Type localVarReturnType = new TypeToken<PortOutResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta solicitudes de portabilidad saliente (asynchronously) ## **Funcionalidad** Recupera el información de solicitudes de portabilidad
     * saliente del Cableoperador &lt;br&gt; ## **Parámetros** Filtros de la consulta. Parámetros: * query - Parámetros que se añaden a la URL. Por
     * ejemplo, en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## |
     * Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- |
     * | iniDate | query | No | Fecha de inicio del intervalo | endDate | query | No | Fecha de fin del intervalo | status | query | No | Estado de la
     * solicitud &lt;br&gt;
     * 
     * @param iniDate
     *            Fecha de inicio del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin del periodo que se quiere recuperar, formato AAAA-MM-DD (optional)
     * @param status
     *            Estado de la petición: &lt;br&gt; * Solicitada&lt;br&gt; * Confirmada,incluye los valores Aceptada Confirmada, Rechazada Confirmada
     *            y Confirmada punto de no retorno.&lt;br&gt; * No_Confirmada, incluye los valores Aceptada Sin Confirmación y Rechazada Sin
     *            Confirmación.&lt;br&gt; * Cancelada (optional)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call portOutAsync(LocalDate iniDate, LocalDate endDate, String status, final ApiCallback<PortOutResponse> callback)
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

        com.squareup.okhttp.Call call = portOutValidateBeforeCall(iniDate, endDate, status, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<PortOutResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for updateAccount
     * 
     * @param body
     *            Actualización de Cliente Residencial (required)
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call updateAccountCall(UpdateAccountRequest body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/accounts/{id}".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call updateAccountValidateBeforeCall(UpdateAccountRequest body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling updateAccount(Async)");
        }
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling updateAccount(Async)");
        }

        com.squareup.okhttp.Call call = updateAccountCall(body, id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Modificación de los datos del cliente ## **Funcionalidad** Modificación de los datos de la cuenta: **Parámetros** Información necesaria de la
     * operación. Parámetros: * path - Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL de la operación.
     * Esto no incluye el host o la ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se
     * añaden a la URL. Por ejemplo, en /items?id&#x3D;### **Información del cliente** | Parámetro | Nombre | Requerido | Descripción | | -----------
     * | ---------------- | --------------------- | ------------------------------------- | | buildingPortal | Portal | No | Portal (domicilio) | door
     * | Puerta | No | Puerta (domicilio) | email | Email | Si | Email | flat | Piso | No | Piso (domicilio) | name | Nombre | Si* | Nombre, si es
     * persona física | phone | Teléfono | Si | Teléfono de contacto | postalCode | Código postal | Si | Código postal (domicilio) | province |
     * Provincia | Si | Provincia (domicilio) | region | Comunidad auto.| Si | Comunidad Autonoma (domicilio) | roadName | Nombre vía | Si | Nombre de
     * la vía (domicilio) | roadNumber | Número | Si | Número de la vía (domicilio) | roadType | Tipo vía | Si | Tipo de la vía (domicilio) | stair |
     * Escalera | No | Escalera (domicilio) | surname | Apellido | Si* | Nombre, si es persona física | town | Ciudad | Si | Ciudad (domicilio) | fax
     * | Fax | No | Fax | mobile | Movil | No | Movil | codigoExterno | Código externo | No | codigoExterno &lt;br&gt;
     * 
     * @param body
     *            Actualización de Cliente Residencial (required)
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String updateAccount(UpdateAccountRequest body, String id) throws ApiException {
        ApiResponse<String> resp = updateAccountWithHttpInfo(body, id);
        return resp.getData();
    }

    /**
     * Modificación de los datos del cliente ## **Funcionalidad** Modificación de los datos de la cuenta: **Parámetros** Información necesaria de la
     * operación. Parámetros: * path - Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL de la operación.
     * Esto no incluye el host o la ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se
     * añaden a la URL. Por ejemplo, en /items?id&#x3D;### **Información del cliente** | Parámetro | Nombre | Requerido | Descripción | | -----------
     * | ---------------- | --------------------- | ------------------------------------- | | buildingPortal | Portal | No | Portal (domicilio) | door
     * | Puerta | No | Puerta (domicilio) | email | Email | Si | Email | flat | Piso | No | Piso (domicilio) | name | Nombre | Si* | Nombre, si es
     * persona física | phone | Teléfono | Si | Teléfono de contacto | postalCode | Código postal | Si | Código postal (domicilio) | province |
     * Provincia | Si | Provincia (domicilio) | region | Comunidad auto.| Si | Comunidad Autonoma (domicilio) | roadName | Nombre vía | Si | Nombre de
     * la vía (domicilio) | roadNumber | Número | Si | Número de la vía (domicilio) | roadType | Tipo vía | Si | Tipo de la vía (domicilio) | stair |
     * Escalera | No | Escalera (domicilio) | surname | Apellido | Si* | Nombre, si es persona física | town | Ciudad | Si | Ciudad (domicilio) | fax
     * | Fax | No | Fax | mobile | Movil | No | Movil | codigoExterno | Código externo | No | codigoExterno &lt;br&gt;
     * 
     * @param body
     *            Actualización de Cliente Residencial (required)
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> updateAccountWithHttpInfo(UpdateAccountRequest body, String id) throws ApiException {
        com.squareup.okhttp.Call call = updateAccountValidateBeforeCall(body, id, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Modificación de los datos del cliente (asynchronously) ## **Funcionalidad** Modificación de los datos de la cuenta: **Parámetros** Información
     * necesaria de la operación. Parámetros: * path - Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL
     * de la operación. Esto no incluye el host o la ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query -
     * Parámetros que se añaden a la URL. Por ejemplo, en /items?id&#x3D;### **Información del cliente** | Parámetro | Nombre | Requerido |
     * Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | buildingPortal | Portal | No
     * | Portal (domicilio) | door | Puerta | No | Puerta (domicilio) | email | Email | Si | Email | flat | Piso | No | Piso (domicilio) | name |
     * Nombre | Si* | Nombre, si es persona física | phone | Teléfono | Si | Teléfono de contacto | postalCode | Código postal | Si | Código postal
     * (domicilio) | province | Provincia | Si | Provincia (domicilio) | region | Comunidad auto.| Si | Comunidad Autonoma (domicilio) | roadName |
     * Nombre vía | Si | Nombre de la vía (domicilio) | roadNumber | Número | Si | Número de la vía (domicilio) | roadType | Tipo vía | Si | Tipo de
     * la vía (domicilio) | stair | Escalera | No | Escalera (domicilio) | surname | Apellido | Si* | Nombre, si es persona física | town | Ciudad |
     * Si | Ciudad (domicilio) | fax | Fax | No | Fax | mobile | Movil | No | Movil | codigoExterno | Código externo | No | codigoExterno &lt;br&gt;
     * 
     * @param body
     *            Actualización de Cliente Residencial (required)
     * @param id
     *            Id de Cliente Residencial (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call updateAccountAsync(UpdateAccountRequest body, String id, final ApiCallback<String> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = updateAccountValidateBeforeCall(body, id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }
}
