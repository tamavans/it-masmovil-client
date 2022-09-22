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
import es.gossan.it.masmovil.client.model.InlineResponse200;
import es.gossan.it.masmovil.client.model.OrdersResponse;
import es.gossan.it.masmovil.client.model.RetryParameters;

public class OrdenApi {
    private ApiClient apiClient;

    public OrdenApi() {
        this(Configuration.getDefaultApiClient());
    }

    public OrdenApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Build call for cancelOI
     * 
     * @param id
     *            Id de orden que se desea cancelar (Id de 18 caracteres) (required)
     * @param motivo
     *            Motivo seleccionado de los devueltos en la operación getMotive (required)
     * @param submotivo
     *            Submotivo seleccionado de los devueltos en la operación getMotive (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call cancelOICall(String id, String motivo, String submotivo,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/order-items/{id}/cancel".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        if (motivo != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("motivo", motivo));
        if (submotivo != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("submotivo", submotivo));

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
        return apiClient.buildCall(localVarPath, "PATCH", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams,
                localVarFormParams, localVarAuthNames, progressRequestListener);
    }

    @SuppressWarnings("rawtypes")
    private com.squareup.okhttp.Call cancelOIValidateBeforeCall(String id, String motivo, String submotivo,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling cancelOI(Async)");
        }
        // verify the required parameter 'motivo' is set
        if (motivo == null) {
            throw new ApiException("Missing the required parameter 'motivo' when calling cancelOI(Async)");
        }
        // verify the required parameter 'submotivo' is set
        if (submotivo == null) {
            throw new ApiException("Missing the required parameter 'submotivo' when calling cancelOI(Async)");
        }

        com.squareup.okhttp.Call call = cancelOICall(id, motivo, submotivo, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Cancela orden ## **Funcionalidad** Cancela una orden en vuelo &lt;br&gt; ## **Parámetros** Información necesaria de la operación. Parámetros: *
     * path - Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host
     * o la ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se añaden a la URL. Por
     * ejemplo, en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## |
     * Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- |
     * | id | path | Si | Id de orden | motivo | query | Si | Motivo seleccionado | submotivo | query | Si | Submotivo seleccionado &lt;br&gt;
     * 
     * @param id
     *            Id de orden que se desea cancelar (Id de 18 caracteres) (required)
     * @param motivo
     *            Motivo seleccionado de los devueltos en la operación getMotive (required)
     * @param submotivo
     *            Submotivo seleccionado de los devueltos en la operación getMotive (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String cancelOI(String id, String motivo, String submotivo) throws ApiException {
        ApiResponse<String> resp = cancelOIWithHttpInfo(id, motivo, submotivo);
        return resp.getData();
    }

    /**
     * Cancela orden ## **Funcionalidad** Cancela una orden en vuelo &lt;br&gt; ## **Parámetros** Información necesaria de la operación. Parámetros: *
     * path - Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL de la operación. Esto no incluye el host
     * o la ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se añaden a la URL. Por
     * ejemplo, en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## |
     * Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- |
     * | id | path | Si | Id de orden | motivo | query | Si | Motivo seleccionado | submotivo | query | Si | Submotivo seleccionado &lt;br&gt;
     * 
     * @param id
     *            Id de orden que se desea cancelar (Id de 18 caracteres) (required)
     * @param motivo
     *            Motivo seleccionado de los devueltos en la operación getMotive (required)
     * @param submotivo
     *            Submotivo seleccionado de los devueltos en la operación getMotive (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> cancelOIWithHttpInfo(String id, String motivo, String submotivo) throws ApiException {
        com.squareup.okhttp.Call call = cancelOIValidateBeforeCall(id, motivo, submotivo, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Cancela orden (asynchronously) ## **Funcionalidad** Cancela una orden en vuelo &lt;br&gt; ## **Parámetros** Información necesaria de la
     * operación. Parámetros: * path - Usada junto con la el path template, donde el valor del parámetro es en realidad parte del URL de la operación.
     * Esto no incluye el host o la ruta base de la API. Por ejemplo, en /items/{itemId}, el parámetro de ruta es itemId. * query - Parámetros que se
     * añaden a la URL. Por ejemplo, en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter
     * Object](https://swagger.io/specification/v2/) ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de orden | motivo | query | Si | Motivo seleccionado |
     * submotivo | query | Si | Submotivo seleccionado &lt;br&gt;
     * 
     * @param id
     *            Id de orden que se desea cancelar (Id de 18 caracteres) (required)
     * @param motivo
     *            Motivo seleccionado de los devueltos en la operación getMotive (required)
     * @param submotivo
     *            Submotivo seleccionado de los devueltos en la operación getMotive (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call cancelOIAsync(String id, String motivo, String submotivo, final ApiCallback<String> callback)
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

        com.squareup.okhttp.Call call = cancelOIValidateBeforeCall(id, motivo, submotivo, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getOIById
     * 
     * @param id
     *            Id del elemento de orden (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getOIByIdCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v2/order-items/{id}".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call getOIByIdValidateBeforeCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getOIById(Async)");
        }

        com.squareup.okhttp.Call call = getOIByIdCall(id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta de orden por su Id ## **Funcionalidad** Consulta información de una orden por Id. La orden debe pertenecer a un cliente de la cartera
     * de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path |
     * Si |Id de orden &lt;br&gt;
     * 
     * @param id
     *            Id del elemento de orden (Id de 18 caracteres) (required)
     * @return InlineResponse200
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public InlineResponse200 getOIById(String id) throws ApiException {
        ApiResponse<InlineResponse200> resp = getOIByIdWithHttpInfo(id);
        return resp.getData();
    }

    /**
     * Consulta de orden por su Id ## **Funcionalidad** Consulta información de una orden por Id. La orden debe pertenecer a un cliente de la cartera
     * de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path |
     * Si |Id de orden &lt;br&gt;
     * 
     * @param id
     *            Id del elemento de orden (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;InlineResponse200&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<InlineResponse200> getOIByIdWithHttpInfo(String id) throws ApiException {
        com.squareup.okhttp.Call call = getOIByIdValidateBeforeCall(id, null, null);
        Type localVarReturnType = new TypeToken<InlineResponse200>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta de orden por su Id (asynchronously) ## **Funcionalidad** Consulta información de una orden por Id. La orden debe pertenecer a un
     * cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción
     * |-----|-----|-----|----- |id| path | Si |Id de orden &lt;br&gt;
     * 
     * @param id
     *            Id del elemento de orden (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getOIByIdAsync(String id, final ApiCallback<InlineResponse200> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getOIByIdValidateBeforeCall(id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<InlineResponse200>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getOIList
     * 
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
     *            Estado de las ordenes (optional)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getOIListCall(BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate, LocalDate endDate,
            String status, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/order-items";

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
    private com.squareup.okhttp.Call getOIListValidateBeforeCall(BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
            LocalDate endDate, String status, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'rowsPerPage' is set
        if (rowsPerPage == null) {
            throw new ApiException("Missing the required parameter 'rowsPerPage' when calling getOIList(Async)");
        }
        // verify the required parameter 'actualPage' is set
        if (actualPage == null) {
            throw new ApiException("Missing the required parameter 'actualPage' when calling getOIList(Async)");
        }

        com.squareup.okhttp.Call call = getOIListCall(rowsPerPage, actualPage, phone, iniDate, endDate, status, progressListener,
                progressRequestListener);
        return call;

    }

    /**
     * Consulta ordenes del Cableoperador ## **Funcionalidad** Consulta información de ordenes de un Cableoperador &lt;br&gt; ## **Parámetros**
     * Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * query - Parámetros que se añaden a la URL. Por
     * ejemplo, en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## |
     * Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- |
     * | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina | phone | query | No | Teléfono por el
     * que se desea filtrar | iniDate | query | No | Fecha de inicio del intervalo | endDate | query | No | Fecha de fin del intervalo | status |
     * query | No | Estado por el que se desea filtrar &lt;br&gt;
     * 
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
     *            Estado de las ordenes (optional)
     * @return OrdersResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public OrdersResponse getOIList(BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate, LocalDate endDate, String status)
            throws ApiException {
        ApiResponse<OrdersResponse> resp = getOIListWithHttpInfo(rowsPerPage, actualPage, phone, iniDate, endDate, status);
        return resp.getData();
    }

    /**
     * Consulta ordenes del Cableoperador ## **Funcionalidad** Consulta información de ordenes de un Cableoperador &lt;br&gt; ## **Parámetros**
     * Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * query - Parámetros que se añaden a la URL. Por
     * ejemplo, en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ## |
     * Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- |
     * | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina | phone | query | No | Teléfono por el
     * que se desea filtrar | iniDate | query | No | Fecha de inicio del intervalo | endDate | query | No | Fecha de fin del intervalo | status |
     * query | No | Estado por el que se desea filtrar &lt;br&gt;
     * 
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
     *            Estado de las ordenes (optional)
     * @return ApiResponse&lt;OrdersResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<OrdersResponse> getOIListWithHttpInfo(BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
            LocalDate endDate, String status) throws ApiException {
        com.squareup.okhttp.Call call = getOIListValidateBeforeCall(rowsPerPage, actualPage, phone, iniDate, endDate, status, null, null);
        Type localVarReturnType = new TypeToken<OrdersResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta ordenes del Cableoperador (asynchronously) ## **Funcionalidad** Consulta información de ordenes de un Cableoperador &lt;br&gt; ##
     * **Parámetros** Información necesaria, configuración de paginación y filtros de la consulta. Parámetros: * query - Parámetros que se añaden a la
     * URL. Por ejemplo, en /items?id&#x3D;###, el parámetro de consulta es id.&lt;br&gt; [Parameter Object](https://swagger.io/specification/v2/) ##
     * | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | -------------------------------------
     * | | rowsPerPage | query | Si | Número de registros por pagina | actualPage | query | Si | Número de pagina | phone | query | No | Teléfono por
     * el que se desea filtrar | iniDate | query | No | Fecha de inicio del intervalo | endDate | query | No | Fecha de fin del intervalo | status |
     * query | No | Estado por el que se desea filtrar &lt;br&gt;
     * 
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
     *            Estado de las ordenes (optional)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getOIListAsync(BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate, LocalDate endDate,
            String status, final ApiCallback<OrdersResponse> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getOIListValidateBeforeCall(rowsPerPage, actualPage, phone, iniDate, endDate, status, progressListener,
                progressRequestListener);
        Type localVarReturnType = new TypeToken<OrdersResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for sendOI
     * 
     * @param id
     *            Id del elemento de orden que se desea reenviar (Id de 18 caracteres) (required)
     * @param body
     *            (optional)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call sendOICall(String id, RetryParameters body, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/order-items/{id}/retry".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call sendOIValidateBeforeCall(String id, RetryParameters body,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling sendOI(Async)");
        }

        com.squareup.okhttp.Call call = sendOICall(id, body, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Reenvia una orden a BPM ## **Funcionalidad** Reenvio de una orden a BPM. La orden debe pertenecer a un cliente de la cartera de clientes del
     * Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de orden
     * &lt;br&gt;
     * 
     * @param id
     *            Id del elemento de orden que se desea reenviar (Id de 18 caracteres) (required)
     * @param body
     *            (optional)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String sendOI(String id, RetryParameters body) throws ApiException {
        ApiResponse<String> resp = sendOIWithHttpInfo(id, body);
        return resp.getData();
    }

    /**
     * Reenvia una orden a BPM ## **Funcionalidad** Reenvio de una orden a BPM. La orden debe pertenecer a un cliente de la cartera de clientes del
     * Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si |Id de orden
     * &lt;br&gt;
     * 
     * @param id
     *            Id del elemento de orden que se desea reenviar (Id de 18 caracteres) (required)
     * @param body
     *            (optional)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> sendOIWithHttpInfo(String id, RetryParameters body) throws ApiException {
        com.squareup.okhttp.Call call = sendOIValidateBeforeCall(id, body, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Reenvia una orden a BPM (asynchronously) ## **Funcionalidad** Reenvio de una orden a BPM. La orden debe pertenecer a un cliente de la cartera
     * de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path |
     * Si |Id de orden &lt;br&gt;
     * 
     * @param id
     *            Id del elemento de orden que se desea reenviar (Id de 18 caracteres) (required)
     * @param body
     *            (optional)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call sendOIAsync(String id, RetryParameters body, final ApiCallback<String> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = sendOIValidateBeforeCall(id, body, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }
}
