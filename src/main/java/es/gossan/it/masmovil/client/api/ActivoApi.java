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
import es.gossan.it.masmovil.client.model.AssetsResponse;
import es.gossan.it.masmovil.client.model.BHistoryResponse;
import es.gossan.it.masmovil.client.model.BarringResponse;
import es.gossan.it.masmovil.client.model.CdrResponse;
import es.gossan.it.masmovil.client.model.ChangeAssetRequest;
import es.gossan.it.masmovil.client.model.DiscAssetDocs;
import es.gossan.it.masmovil.client.model.HistoryResponse;
import es.gossan.it.masmovil.client.model.IdBarringsBody;
import es.gossan.it.masmovil.client.model.IdCallforwardingBody;
import es.gossan.it.masmovil.client.model.IdChangesimBody;
import es.gossan.it.masmovil.client.model.InlineResponse2001;
import es.gossan.it.masmovil.client.model.UsageResponse;

public class ActivoApi {
    private ApiClient apiClient;

    public ActivoApi() {
        this(Configuration.getDefaultApiClient());
    }

    public ActivoApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Build call for cancelAsset
     * 
     * @param body
     *            Documentación a adjuntar en formato BASE64 (required)
     * @param dni
     *            Documento Nacional de Identificación (required)
     * @param nombre
     *            Nombre del cliente (required)
     * @param apellidos
     *            Apellidos del cliente (required)
     * @param motivo
     *            Motivo, seleccionado de getDiscMotive (required)
     * @param submotivo
     *            Submotivo, seleccionado de getDiscMotive (required)
     * @param id
     *            Id de 18 caracteres de la Activo que se desea solicitar la baja (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call cancelAssetCall(DiscAssetDocs body, String dni, String nombre, String apellidos, String motivo, String submotivo,
            String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v2/assets/{id}/disconnect".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        if (dni != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("dni", dni));
        if (nombre != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("nombre", nombre));
        if (apellidos != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("apellidos", apellidos));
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
    private com.squareup.okhttp.Call cancelAssetValidateBeforeCall(DiscAssetDocs body, String dni, String nombre, String apellidos, String motivo,
            String submotivo, String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling cancelAsset(Async)");
        }
        // verify the required parameter 'dni' is set
        if (dni == null) {
            throw new ApiException("Missing the required parameter 'dni' when calling cancelAsset(Async)");
        }
        // verify the required parameter 'nombre' is set
        if (nombre == null) {
            throw new ApiException("Missing the required parameter 'nombre' when calling cancelAsset(Async)");
        }
        // verify the required parameter 'apellidos' is set
        if (apellidos == null) {
            throw new ApiException("Missing the required parameter 'apellidos' when calling cancelAsset(Async)");
        }
        // verify the required parameter 'motivo' is set
        if (motivo == null) {
            throw new ApiException("Missing the required parameter 'motivo' when calling cancelAsset(Async)");
        }
        // verify the required parameter 'submotivo' is set
        if (submotivo == null) {
            throw new ApiException("Missing the required parameter 'submotivo' when calling cancelAsset(Async)");
        }
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling cancelAsset(Async)");
        }

        com.squareup.okhttp.Call call = cancelAssetCall(body, dni, nombre, apellidos, motivo, submotivo, id, progressListener,
                progressRequestListener);
        return call;

    }

    /**
     * Solicitud de baja de un activo ## **Funcionalidad** Solicitud de baja de un activo &lt;br&gt; ## **Parámetros** Información necesaria de la
     * operación. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- |
     * ------------------------------------- | | id | path | Si | Id de activo | dni | query | Si | Número de documento | nombre | query | Si | Nombre
     * del cliente residencial | apellidos | query | Si | Apellidos del cliente residencial | motivo | query | Si | Motivo de la baja | submotivo |
     * query | Si | Submotivo de la baja | uploadDocs | body | Si | Copia documentación y documento de baja en formato BASE64 &lt;br&gt;
     * 
     * @param body
     *            Documentación a adjuntar en formato BASE64 (required)
     * @param dni
     *            Documento Nacional de Identificación (required)
     * @param nombre
     *            Nombre del cliente (required)
     * @param apellidos
     *            Apellidos del cliente (required)
     * @param motivo
     *            Motivo, seleccionado de getDiscMotive (required)
     * @param submotivo
     *            Submotivo, seleccionado de getDiscMotive (required)
     * @param id
     *            Id de 18 caracteres de la Activo que se desea solicitar la baja (required)
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public void cancelAsset(DiscAssetDocs body, String dni, String nombre, String apellidos, String motivo, String submotivo, String id)
            throws ApiException {
        cancelAssetWithHttpInfo(body, dni, nombre, apellidos, motivo, submotivo, id);
    }

    /**
     * Solicitud de baja de un activo ## **Funcionalidad** Solicitud de baja de un activo &lt;br&gt; ## **Parámetros** Información necesaria de la
     * operación. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- |
     * ------------------------------------- | | id | path | Si | Id de activo | dni | query | Si | Número de documento | nombre | query | Si | Nombre
     * del cliente residencial | apellidos | query | Si | Apellidos del cliente residencial | motivo | query | Si | Motivo de la baja | submotivo |
     * query | Si | Submotivo de la baja | uploadDocs | body | Si | Copia documentación y documento de baja en formato BASE64 &lt;br&gt;
     * 
     * @param body
     *            Documentación a adjuntar en formato BASE64 (required)
     * @param dni
     *            Documento Nacional de Identificación (required)
     * @param nombre
     *            Nombre del cliente (required)
     * @param apellidos
     *            Apellidos del cliente (required)
     * @param motivo
     *            Motivo, seleccionado de getDiscMotive (required)
     * @param submotivo
     *            Submotivo, seleccionado de getDiscMotive (required)
     * @param id
     *            Id de 18 caracteres de la Activo que se desea solicitar la baja (required)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<Void> cancelAssetWithHttpInfo(DiscAssetDocs body, String dni, String nombre, String apellidos, String motivo, String submotivo,
            String id) throws ApiException {
        com.squareup.okhttp.Call call = cancelAssetValidateBeforeCall(body, dni, nombre, apellidos, motivo, submotivo, id, null, null);
        return apiClient.execute(call);
    }

    /**
     * Solicitud de baja de un activo (asynchronously) ## **Funcionalidad** Solicitud de baja de un activo &lt;br&gt; ## **Parámetros** Información
     * necesaria de la operación. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de activo | dni | query | Si | Número de documento |
     * nombre | query | Si | Nombre del cliente residencial | apellidos | query | Si | Apellidos del cliente residencial | motivo | query | Si |
     * Motivo de la baja | submotivo | query | Si | Submotivo de la baja | uploadDocs | body | Si | Copia documentación y documento de baja en formato
     * BASE64 &lt;br&gt;
     * 
     * @param body
     *            Documentación a adjuntar en formato BASE64 (required)
     * @param dni
     *            Documento Nacional de Identificación (required)
     * @param nombre
     *            Nombre del cliente (required)
     * @param apellidos
     *            Apellidos del cliente (required)
     * @param motivo
     *            Motivo, seleccionado de getDiscMotive (required)
     * @param submotivo
     *            Submotivo, seleccionado de getDiscMotive (required)
     * @param id
     *            Id de 18 caracteres de la Activo que se desea solicitar la baja (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call cancelAssetAsync(DiscAssetDocs body, String dni, String nombre, String apellidos, String motivo, String submotivo,
            String id, final ApiCallback<Void> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = cancelAssetValidateBeforeCall(body, dni, nombre, apellidos, motivo, submotivo, id, progressListener,
                progressRequestListener);
        apiClient.executeAsync(call, callback);
        return call;
    }

    /**
     * Build call for changeAsset
     * 
     * @param body
     *            Cambio sobre Activo de un Cliente Residencial (required)
     * @param id
     *            Id del activo para el que se va a realizar la petición (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call changeAssetCall(ChangeAssetRequest body, String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/assets/{id}/change-asset".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call changeAssetValidateBeforeCall(ChangeAssetRequest body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling changeAsset(Async)");
        }
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling changeAsset(Async)");
        }

        com.squareup.okhttp.Call call = changeAssetCall(body, id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Solicitud de modificación en un activo de cliente residencial, plan de precios, añadir bonos adicionales/promociones o eliminar bonos
     * adicionales/promociones Dependencias: - Consulta de catálogo, para conocer la oferta comercial correspondiente para el cableoperador debe
     * consultarse el servicio &#x60;/query-util/catalog GET&#x60; - En caso de Cambio de Plan de precio debe rellenarse: - **sharedBond:** Si es
     * Tarifa Compartida se debe rellenar el apartado de SharedBond: - **productId:** Id del Producto (Rellenar si se quiere Bono Compartido Nuevo) -
     * **productRelation:** Prod Relacionado (Rellenar si se quiere asociar a un Activo Bono existente) - **percentConsumption:** Porcentaje Consumo
     * (Obligatorio) -**assetInfo:** Bloque de información del Cambio a realizar. - **productId:** Id del Producto (Rellenar si se quiere Cambio de
     * Tarifa) - **executeDate:** Fecha de ejecución del Cambio de Tarifa (Rellenar si se quiere Cambio de Tarifa) - **additionalBonds:**: Rellenar en
     * caso de Añadir Bonos Adicionales: - **id:** Id del Producto (Obligatorio) - **qty:** Cantidad (Obligatorio) - **promotions:**: Rellenar en caso
     * de Añadir Promociones: - **id:** Id del Producto (Obligatorio) - **qty:** Cantidad (Obligatorio) - **removeBonds:** Rellenar en caso de
     * Eliminar Bonos: - **assetId:** Id del Activo que se quiera dar de baja (Obligatorio) - **removePromotions:** Rellenar en caso de Eliminar
     * Promociones: - **assetId:** Id del Activo que se quiera dar de baja (Obligatorio)
     * 
     * @param body
     *            Cambio sobre Activo de un Cliente Residencial (required)
     * @param id
     *            Id del activo para el que se va a realizar la petición (Id de 18 caracteres) (required)
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public void changeAsset(ChangeAssetRequest body, String id) throws ApiException {
        changeAssetWithHttpInfo(body, id);
    }

    /**
     * Solicitud de modificación en un activo de cliente residencial, plan de precios, añadir bonos adicionales/promociones o eliminar bonos
     * adicionales/promociones Dependencias: - Consulta de catálogo, para conocer la oferta comercial correspondiente para el cableoperador debe
     * consultarse el servicio &#x60;/query-util/catalog GET&#x60; - En caso de Cambio de Plan de precio debe rellenarse: - **sharedBond:** Si es
     * Tarifa Compartida se debe rellenar el apartado de SharedBond: - **productId:** Id del Producto (Rellenar si se quiere Bono Compartido Nuevo) -
     * **productRelation:** Prod Relacionado (Rellenar si se quiere asociar a un Activo Bono existente) - **percentConsumption:** Porcentaje Consumo
     * (Obligatorio) -**assetInfo:** Bloque de información del Cambio a realizar. - **productId:** Id del Producto (Rellenar si se quiere Cambio de
     * Tarifa) - **executeDate:** Fecha de ejecución del Cambio de Tarifa (Rellenar si se quiere Cambio de Tarifa) - **additionalBonds:**: Rellenar en
     * caso de Añadir Bonos Adicionales: - **id:** Id del Producto (Obligatorio) - **qty:** Cantidad (Obligatorio) - **promotions:**: Rellenar en caso
     * de Añadir Promociones: - **id:** Id del Producto (Obligatorio) - **qty:** Cantidad (Obligatorio) - **removeBonds:** Rellenar en caso de
     * Eliminar Bonos: - **assetId:** Id del Activo que se quiera dar de baja (Obligatorio) - **removePromotions:** Rellenar en caso de Eliminar
     * Promociones: - **assetId:** Id del Activo que se quiera dar de baja (Obligatorio)
     * 
     * @param body
     *            Cambio sobre Activo de un Cliente Residencial (required)
     * @param id
     *            Id del activo para el que se va a realizar la petición (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<Void> changeAssetWithHttpInfo(ChangeAssetRequest body, String id) throws ApiException {
        com.squareup.okhttp.Call call = changeAssetValidateBeforeCall(body, id, null, null);
        return apiClient.execute(call);
    }

    /**
     * Solicitud de modificación en un activo de cliente residencial, plan de precios, añadir bonos adicionales/promociones o eliminar bonos
     * adicionales/promociones (asynchronously) Dependencias: - Consulta de catálogo, para conocer la oferta comercial correspondiente para el
     * cableoperador debe consultarse el servicio &#x60;/query-util/catalog GET&#x60; - En caso de Cambio de Plan de precio debe rellenarse: -
     * **sharedBond:** Si es Tarifa Compartida se debe rellenar el apartado de SharedBond: - **productId:** Id del Producto (Rellenar si se quiere
     * Bono Compartido Nuevo) - **productRelation:** Prod Relacionado (Rellenar si se quiere asociar a un Activo Bono existente) -
     * **percentConsumption:** Porcentaje Consumo (Obligatorio) -**assetInfo:** Bloque de información del Cambio a realizar. - **productId:** Id del
     * Producto (Rellenar si se quiere Cambio de Tarifa) - **executeDate:** Fecha de ejecución del Cambio de Tarifa (Rellenar si se quiere Cambio de
     * Tarifa) - **additionalBonds:**: Rellenar en caso de Añadir Bonos Adicionales: - **id:** Id del Producto (Obligatorio) - **qty:** Cantidad
     * (Obligatorio) - **promotions:**: Rellenar en caso de Añadir Promociones: - **id:** Id del Producto (Obligatorio) - **qty:** Cantidad
     * (Obligatorio) - **removeBonds:** Rellenar en caso de Eliminar Bonos: - **assetId:** Id del Activo que se quiera dar de baja (Obligatorio) -
     * **removePromotions:** Rellenar en caso de Eliminar Promociones: - **assetId:** Id del Activo que se quiera dar de baja (Obligatorio)
     * 
     * @param body
     *            Cambio sobre Activo de un Cliente Residencial (required)
     * @param id
     *            Id del activo para el que se va a realizar la petición (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call changeAssetAsync(ChangeAssetRequest body, String id, final ApiCallback<Void> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = changeAssetValidateBeforeCall(body, id, progressListener, progressRequestListener);
        apiClient.executeAsync(call, callback);
        return call;
    }

    /**
     * Build call for changeSIM
     * 
     * @param body
     *            &lt;b&gt;Importante:&lt;/b&gt;Debemos tener en cuenta que para realizar la llamada de manera correcta tenemos que incluir dos
     *            documento, el prímero será una Copia del Documento y el segundo una Copia de la solicitud.&lt;/br&gt;&lt;/br&gt; Para evitar
     *            situaciones de fraude ante un reemplazo de SIM de un cliente, es importante que compruebes la identidad del solicitante y que la
     *            solicitud corresponde con el titular legal de la suscripción móvil.Por ello, debes solicitar al cliente que complete el formulario
     *            de solicitud de duplicado de SIM firmada, escanéalo y adjunta una copia a la solicitud, así como una copia del documento de
     *            identidad.En caso de que no se cumplan estos requisitos de verificación, los casos de posible fraude o uso indebido de la
     *            suscripción reemplazada será responsabilidad del operador/ distribuidor autorizado que la gestionó, reservándose XFERA Móviles SAU
     *            el derecho a interponer contra él las acciones legales necesarias para el resarcimiento de los perjuicios ocasionados (required)
     * @param id
     *            Id del activo para el que se va a solicitar el reemplazo de la tarjeta SIM (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call changeSIMCall(IdChangesimBody body, String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v2/assets/{id}/change-sim".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call changeSIMValidateBeforeCall(IdChangesimBody body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling changeSIM(Async)");
        }
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling changeSIM(Async)");
        }

        com.squareup.okhttp.Call call = changeSIMCall(body, id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Alta solicitud de reemplazo SIM ## **Funcionalidad** Solicitud de nueva SIM &lt;br&gt; ## **Parámetros** Información necesaria. Parámetros: ##
     * | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | -------------------------------------
     * | | id | path | Si | Id de activo | iccid | query | Si | ICCID de la nueva tarjeta SIM | name | query | Si | Nombre de la Cuenta | surname |
     * query | Si | Segundo nombre de la Cuenta | document | body | Si | Número de documento | documentsCopy | body | Si | Copia a la solicitud, así
     * como una copia del documento de identidad. &lt;br&gt;
     * 
     * @param body
     *            &lt;b&gt;Importante:&lt;/b&gt;Debemos tener en cuenta que para realizar la llamada de manera correcta tenemos que incluir dos
     *            documento, el prímero será una Copia del Documento y el segundo una Copia de la solicitud.&lt;/br&gt;&lt;/br&gt; Para evitar
     *            situaciones de fraude ante un reemplazo de SIM de un cliente, es importante que compruebes la identidad del solicitante y que la
     *            solicitud corresponde con el titular legal de la suscripción móvil.Por ello, debes solicitar al cliente que complete el formulario
     *            de solicitud de duplicado de SIM firmada, escanéalo y adjunta una copia a la solicitud, así como una copia del documento de
     *            identidad.En caso de que no se cumplan estos requisitos de verificación, los casos de posible fraude o uso indebido de la
     *            suscripción reemplazada será responsabilidad del operador/ distribuidor autorizado que la gestionó, reservándose XFERA Móviles SAU
     *            el derecho a interponer contra él las acciones legales necesarias para el resarcimiento de los perjuicios ocasionados (required)
     * @param id
     *            Id del activo para el que se va a solicitar el reemplazo de la tarjeta SIM (Id de 18 caracteres) (required)
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public void changeSIM(IdChangesimBody body, String id) throws ApiException {
        changeSIMWithHttpInfo(body, id);
    }

    /**
     * Alta solicitud de reemplazo SIM ## **Funcionalidad** Solicitud de nueva SIM &lt;br&gt; ## **Parámetros** Información necesaria. Parámetros: ##
     * | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | -------------------------------------
     * | | id | path | Si | Id de activo | iccid | query | Si | ICCID de la nueva tarjeta SIM | name | query | Si | Nombre de la Cuenta | surname |
     * query | Si | Segundo nombre de la Cuenta | document | body | Si | Número de documento | documentsCopy | body | Si | Copia a la solicitud, así
     * como una copia del documento de identidad. &lt;br&gt;
     * 
     * @param body
     *            &lt;b&gt;Importante:&lt;/b&gt;Debemos tener en cuenta que para realizar la llamada de manera correcta tenemos que incluir dos
     *            documento, el prímero será una Copia del Documento y el segundo una Copia de la solicitud.&lt;/br&gt;&lt;/br&gt; Para evitar
     *            situaciones de fraude ante un reemplazo de SIM de un cliente, es importante que compruebes la identidad del solicitante y que la
     *            solicitud corresponde con el titular legal de la suscripción móvil.Por ello, debes solicitar al cliente que complete el formulario
     *            de solicitud de duplicado de SIM firmada, escanéalo y adjunta una copia a la solicitud, así como una copia del documento de
     *            identidad.En caso de que no se cumplan estos requisitos de verificación, los casos de posible fraude o uso indebido de la
     *            suscripción reemplazada será responsabilidad del operador/ distribuidor autorizado que la gestionó, reservándose XFERA Móviles SAU
     *            el derecho a interponer contra él las acciones legales necesarias para el resarcimiento de los perjuicios ocasionados (required)
     * @param id
     *            Id del activo para el que se va a solicitar el reemplazo de la tarjeta SIM (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<Void> changeSIMWithHttpInfo(IdChangesimBody body, String id) throws ApiException {
        com.squareup.okhttp.Call call = changeSIMValidateBeforeCall(body, id, null, null);
        return apiClient.execute(call);
    }

    /**
     * Alta solicitud de reemplazo SIM (asynchronously) ## **Funcionalidad** Solicitud de nueva SIM &lt;br&gt; ## **Parámetros** Información
     * necesaria. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- |
     * ------------------------------------- | | id | path | Si | Id de activo | iccid | query | Si | ICCID de la nueva tarjeta SIM | name | query |
     * Si | Nombre de la Cuenta | surname | query | Si | Segundo nombre de la Cuenta | document | body | Si | Número de documento | documentsCopy |
     * body | Si | Copia a la solicitud, así como una copia del documento de identidad. &lt;br&gt;
     * 
     * @param body
     *            &lt;b&gt;Importante:&lt;/b&gt;Debemos tener en cuenta que para realizar la llamada de manera correcta tenemos que incluir dos
     *            documento, el prímero será una Copia del Documento y el segundo una Copia de la solicitud.&lt;/br&gt;&lt;/br&gt; Para evitar
     *            situaciones de fraude ante un reemplazo de SIM de un cliente, es importante que compruebes la identidad del solicitante y que la
     *            solicitud corresponde con el titular legal de la suscripción móvil.Por ello, debes solicitar al cliente que complete el formulario
     *            de solicitud de duplicado de SIM firmada, escanéalo y adjunta una copia a la solicitud, así como una copia del documento de
     *            identidad.En caso de que no se cumplan estos requisitos de verificación, los casos de posible fraude o uso indebido de la
     *            suscripción reemplazada será responsabilidad del operador/ distribuidor autorizado que la gestionó, reservándose XFERA Móviles SAU
     *            el derecho a interponer contra él las acciones legales necesarias para el resarcimiento de los perjuicios ocasionados (required)
     * @param id
     *            Id del activo para el que se va a solicitar el reemplazo de la tarjeta SIM (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call changeSIMAsync(IdChangesimBody body, String id, final ApiCallback<Void> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = changeSIMValidateBeforeCall(body, id, progressListener, progressRequestListener);
        apiClient.executeAsync(call, callback);
        return call;
    }

    /**
     * Build call for getAssetById
     * 
     * @param id
     *            Id del activo (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getAssetByIdCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v2/assets/{id}".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call getAssetByIdValidateBeforeCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getAssetById(Async)");
        }

        com.squareup.okhttp.Call call = getAssetByIdCall(id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta un activo único ## **Funcionalidad** Consulta información de un activo por Id. El activo debe pertenecer a un cliente de la cartera de
     * clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si
     * |Id de activo &lt;br&gt;
     * 
     * @param id
     *            Id del activo (Id de 18 caracteres) (required)
     * @return InlineResponse2001
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public InlineResponse2001 getAssetById(String id) throws ApiException {
        ApiResponse<InlineResponse2001> resp = getAssetByIdWithHttpInfo(id);
        return resp.getData();
    }

    /**
     * Consulta un activo único ## **Funcionalidad** Consulta información de un activo por Id. El activo debe pertenecer a un cliente de la cartera de
     * clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción |-----|-----|-----|----- |id| path | Si
     * |Id de activo &lt;br&gt;
     * 
     * @param id
     *            Id del activo (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;InlineResponse2001&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<InlineResponse2001> getAssetByIdWithHttpInfo(String id) throws ApiException {
        com.squareup.okhttp.Call call = getAssetByIdValidateBeforeCall(id, null, null);
        Type localVarReturnType = new TypeToken<InlineResponse2001>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta un activo único (asynchronously) ## **Funcionalidad** Consulta información de un activo por Id. El activo debe pertenecer a un cliente
     * de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción
     * |-----|-----|-----|----- |id| path | Si |Id de activo &lt;br&gt;
     * 
     * @param id
     *            Id del activo (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getAssetByIdAsync(String id, final ApiCallback<InlineResponse2001> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getAssetByIdValidateBeforeCall(id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<InlineResponse2001>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getAssetList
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
     *            Estado de los activos (optional)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getAssetListCall(BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
            LocalDate endDate, String status, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v2/assets";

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
    private com.squareup.okhttp.Call getAssetListValidateBeforeCall(BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
            LocalDate endDate, String status, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'rowsPerPage' is set
        if (rowsPerPage == null) {
            throw new ApiException("Missing the required parameter 'rowsPerPage' when calling getAssetList(Async)");
        }
        // verify the required parameter 'actualPage' is set
        if (actualPage == null) {
            throw new ApiException("Missing the required parameter 'actualPage' when calling getAssetList(Async)");
        }

        com.squareup.okhttp.Call call = getAssetListCall(rowsPerPage, actualPage, phone, iniDate, endDate, status, progressListener,
                progressRequestListener);
        return call;

    }

    /**
     * Consulta activos del Cableoperador ## **Funcionalidad** Consulta información de activos de un Cableoperador &lt;br&gt; ## **Parámetros**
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
     *            Estado de los activos (optional)
     * @return AssetsResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public AssetsResponse getAssetList(BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate, LocalDate endDate,
            String status) throws ApiException {
        ApiResponse<AssetsResponse> resp = getAssetListWithHttpInfo(rowsPerPage, actualPage, phone, iniDate, endDate, status);
        return resp.getData();
    }

    /**
     * Consulta activos del Cableoperador ## **Funcionalidad** Consulta información de activos de un Cableoperador &lt;br&gt; ## **Parámetros**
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
     *            Estado de los activos (optional)
     * @return ApiResponse&lt;AssetsResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<AssetsResponse> getAssetListWithHttpInfo(BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
            LocalDate endDate, String status) throws ApiException {
        com.squareup.okhttp.Call call = getAssetListValidateBeforeCall(rowsPerPage, actualPage, phone, iniDate, endDate, status, null, null);
        Type localVarReturnType = new TypeToken<AssetsResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta activos del Cableoperador (asynchronously) ## **Funcionalidad** Consulta información de activos de un Cableoperador &lt;br&gt; ##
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
     *            Estado de los activos (optional)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getAssetListAsync(BigDecimal rowsPerPage, BigDecimal actualPage, String phone, LocalDate iniDate,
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

        com.squareup.okhttp.Call call = getAssetListValidateBeforeCall(rowsPerPage, actualPage, phone, iniDate, endDate, status, progressListener,
                progressRequestListener);
        Type localVarReturnType = new TypeToken<AssetsResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getBarringHistory
     * 
     * @param id
     *            Id del activo para el que se va a consultar el histórico de barrings (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de búsqueda del histórico, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin de búsqueda del histórico, formato AAAA-MM-DD (optional)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getBarringHistoryCall(String id, LocalDate iniDate, LocalDate endDate,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/assets/{id}/barrings-history".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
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
    private com.squareup.okhttp.Call getBarringHistoryValidateBeforeCall(String id, LocalDate iniDate, LocalDate endDate,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getBarringHistory(Async)");
        }

        com.squareup.okhttp.Call call = getBarringHistoryCall(id, iniDate, endDate, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta histórico de estados de red ## **Funcionalidad** Consulta información de histórico de estados de red de un activo. El activo debe
     * pertenecer a un cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria y definición del
     * intervalo de fechas de la consulta. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de activo | iniDate | query | No | Fecha de inicio del
     * intervalo | endDate | query | No | Fecha de fin del intervalo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar el histórico de barrings (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de búsqueda del histórico, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin de búsqueda del histórico, formato AAAA-MM-DD (optional)
     * @return BHistoryResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public BHistoryResponse getBarringHistory(String id, LocalDate iniDate, LocalDate endDate) throws ApiException {
        ApiResponse<BHistoryResponse> resp = getBarringHistoryWithHttpInfo(id, iniDate, endDate);
        return resp.getData();
    }

    /**
     * Consulta histórico de estados de red ## **Funcionalidad** Consulta información de histórico de estados de red de un activo. El activo debe
     * pertenecer a un cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria y definición del
     * intervalo de fechas de la consulta. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de activo | iniDate | query | No | Fecha de inicio del
     * intervalo | endDate | query | No | Fecha de fin del intervalo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar el histórico de barrings (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de búsqueda del histórico, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin de búsqueda del histórico, formato AAAA-MM-DD (optional)
     * @return ApiResponse&lt;BHistoryResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<BHistoryResponse> getBarringHistoryWithHttpInfo(String id, LocalDate iniDate, LocalDate endDate) throws ApiException {
        com.squareup.okhttp.Call call = getBarringHistoryValidateBeforeCall(id, iniDate, endDate, null, null);
        Type localVarReturnType = new TypeToken<BHistoryResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta histórico de estados de red (asynchronously) ## **Funcionalidad** Consulta información de histórico de estados de red de un activo. El
     * activo debe pertenecer a un cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria y definición
     * del intervalo de fechas de la consulta. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de activo | iniDate | query | No | Fecha de inicio del
     * intervalo | endDate | query | No | Fecha de fin del intervalo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar el histórico de barrings (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de búsqueda del histórico, formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin de búsqueda del histórico, formato AAAA-MM-DD (optional)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getBarringHistoryAsync(String id, LocalDate iniDate, LocalDate endDate,
            final ApiCallback<BHistoryResponse> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getBarringHistoryValidateBeforeCall(id, iniDate, endDate, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<BHistoryResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getBarringSt
     * 
     * @param id
     *            Id del activo para el que se va a consultar barrings (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getBarringStCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/assets/{id}/network-status".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call getBarringStValidateBeforeCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getBarringSt(Async)");
        }

        com.squareup.okhttp.Call call = getBarringStCall(id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta estado barrings ## **Funcionalidad** Consulta información de estado de barrings de un activo. El activo debe pertenecer a un cliente
     * de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción
     * |-----|-----|-----|----- |id| path | Si |Id de activo **Como probar este endpoint** Debido a que no existe integración con otros sistemas desde
     * el entorno de test, estas pruebas deben realizarse con el siguiente MSISDN, 633804855, para ello, vamos a realizar una busqueda del activo del
     * telefono indicado, &#x60;/assets?rowsPerPage&#x3D;5&amp;actualPage&#x3D;1&amp;phone&#x3D;633804855&#x60;, el id de activo recuperado será el
     * empleado en el test del endpoint &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar barrings (Id de 18 caracteres) (required)
     * @return BarringResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public BarringResponse getBarringSt(String id) throws ApiException {
        ApiResponse<BarringResponse> resp = getBarringStWithHttpInfo(id);
        return resp.getData();
    }

    /**
     * Consulta estado barrings ## **Funcionalidad** Consulta información de estado de barrings de un activo. El activo debe pertenecer a un cliente
     * de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción
     * |-----|-----|-----|----- |id| path | Si |Id de activo **Como probar este endpoint** Debido a que no existe integración con otros sistemas desde
     * el entorno de test, estas pruebas deben realizarse con el siguiente MSISDN, 633804855, para ello, vamos a realizar una busqueda del activo del
     * telefono indicado, &#x60;/assets?rowsPerPage&#x3D;5&amp;actualPage&#x3D;1&amp;phone&#x3D;633804855&#x60;, el id de activo recuperado será el
     * empleado en el test del endpoint &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar barrings (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;BarringResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<BarringResponse> getBarringStWithHttpInfo(String id) throws ApiException {
        com.squareup.okhttp.Call call = getBarringStValidateBeforeCall(id, null, null);
        Type localVarReturnType = new TypeToken<BarringResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta estado barrings (asynchronously) ## **Funcionalidad** Consulta información de estado de barrings de un activo. El activo debe
     * pertenecer a un cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción
     * |-----|-----|-----|----- |id| path | Si |Id de activo **Como probar este endpoint** Debido a que no existe integración con otros sistemas desde
     * el entorno de test, estas pruebas deben realizarse con el siguiente MSISDN, 633804855, para ello, vamos a realizar una busqueda del activo del
     * telefono indicado, &#x60;/assets?rowsPerPage&#x3D;5&amp;actualPage&#x3D;1&amp;phone&#x3D;633804855&#x60;, el id de activo recuperado será el
     * empleado en el test del endpoint &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar barrings (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getBarringStAsync(String id, final ApiCallback<BarringResponse> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getBarringStValidateBeforeCall(id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<BarringResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getCDR
     * 
     * @param id
     *            Id del activo para el que se va a consultar CDRs (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de busqueda del periodo de facturación formato AAAA-MM-DD (required)
     * @param endDate
     *            Fecha de fin de busqueda del periodo de facturación formato AAAA-MM-DD (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getCDRCall(String id, LocalDate iniDate, LocalDate endDate,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/assets/{id}/cdrs".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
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
    private com.squareup.okhttp.Call getCDRValidateBeforeCall(String id, LocalDate iniDate, LocalDate endDate,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getCDR(Async)");
        }
        // verify the required parameter 'iniDate' is set
        if (iniDate == null) {
            throw new ApiException("Missing the required parameter 'iniDate' when calling getCDR(Async)");
        }
        // verify the required parameter 'endDate' is set
        if (endDate == null) {
            throw new ApiException("Missing the required parameter 'endDate' when calling getCDR(Async)");
        }

        com.squareup.okhttp.Call call = getCDRCall(id, iniDate, endDate, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta CDRs ## **Funcionalidad** Consulta información de CDRs de un activo &lt;br&gt; ## **Parámetros** Información necesaria y definición
     * del intervalo de fechas de la consulta. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de activo | iniDate | query | Si | Fecha de inicio del
     * intervalo | endDate | query | Si | Fecha de fin del intervalo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar CDRs (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de busqueda del periodo de facturación formato AAAA-MM-DD (required)
     * @param endDate
     *            Fecha de fin de busqueda del periodo de facturación formato AAAA-MM-DD (required)
     * @return CdrResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public CdrResponse getCDR(String id, LocalDate iniDate, LocalDate endDate) throws ApiException {
        ApiResponse<CdrResponse> resp = getCDRWithHttpInfo(id, iniDate, endDate);
        return resp.getData();
    }

    /**
     * Consulta CDRs ## **Funcionalidad** Consulta información de CDRs de un activo &lt;br&gt; ## **Parámetros** Información necesaria y definición
     * del intervalo de fechas de la consulta. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de activo | iniDate | query | Si | Fecha de inicio del
     * intervalo | endDate | query | Si | Fecha de fin del intervalo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar CDRs (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de busqueda del periodo de facturación formato AAAA-MM-DD (required)
     * @param endDate
     *            Fecha de fin de busqueda del periodo de facturación formato AAAA-MM-DD (required)
     * @return ApiResponse&lt;CdrResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<CdrResponse> getCDRWithHttpInfo(String id, LocalDate iniDate, LocalDate endDate) throws ApiException {
        com.squareup.okhttp.Call call = getCDRValidateBeforeCall(id, iniDate, endDate, null, null);
        Type localVarReturnType = new TypeToken<CdrResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta CDRs (asynchronously) ## **Funcionalidad** Consulta información de CDRs de un activo &lt;br&gt; ## **Parámetros** Información
     * necesaria y definición del intervalo de fechas de la consulta. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- |
     * ---------------- | --------------------- | ------------------------------------- | | id | path | Si | Id de activo | iniDate | query | Si |
     * Fecha de inicio del intervalo | endDate | query | Si | Fecha de fin del intervalo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar CDRs (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de busqueda del periodo de facturación formato AAAA-MM-DD (required)
     * @param endDate
     *            Fecha de fin de busqueda del periodo de facturación formato AAAA-MM-DD (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getCDRAsync(String id, LocalDate iniDate, LocalDate endDate, final ApiCallback<CdrResponse> callback)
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

        com.squareup.okhttp.Call call = getCDRValidateBeforeCall(id, iniDate, endDate, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<CdrResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getContract
     * 
     * @param id
     *            Id del activo para el que se va a consultar contrato (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getContractCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/assets/{id}/contract".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call getContractValidateBeforeCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getContract(Async)");
        }

        com.squareup.okhttp.Call call = getContractCall(id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta contrato ## **Funcionalidad** Consulta contrato de un activo &lt;br&gt; ## **Parámetros** Información necesaria de la operación.
     * Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- |
     * ------------------------------------- | | id | path | Si | Id de activo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar contrato (Id de 18 caracteres) (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String getContract(String id) throws ApiException {
        ApiResponse<String> resp = getContractWithHttpInfo(id);
        return resp.getData();
    }

    /**
     * Consulta contrato ## **Funcionalidad** Consulta contrato de un activo &lt;br&gt; ## **Parámetros** Información necesaria de la operación.
     * Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- |
     * ------------------------------------- | | id | path | Si | Id de activo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar contrato (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> getContractWithHttpInfo(String id) throws ApiException {
        com.squareup.okhttp.Call call = getContractValidateBeforeCall(id, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta contrato (asynchronously) ## **Funcionalidad** Consulta contrato de un activo &lt;br&gt; ## **Parámetros** Información necesaria de la
     * operación. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- |
     * ------------------------------------- | | id | path | Si | Id de activo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar contrato (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getContractAsync(String id, final ApiCallback<String> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getContractValidateBeforeCall(id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getHTarifa
     * 
     * @param id
     *            Id del activo para el que se va a consultar el histórico de tarifas (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getHTarifaCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v2/assets/{id}/history".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call getHTarifaValidateBeforeCall(String id, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getHTarifa(Async)");
        }

        com.squareup.okhttp.Call call = getHTarifaCall(id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta histórico de tarifas ## **Funcionalidad** Consulta información de histórico de tarifas de un activo. El activo debe pertenecer a un
     * cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción
     * |-----|-----|-----|----- |id| path | Si |Id de activo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar el histórico de tarifas (Id de 18 caracteres) (required)
     * @return HistoryResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public HistoryResponse getHTarifa(String id) throws ApiException {
        ApiResponse<HistoryResponse> resp = getHTarifaWithHttpInfo(id);
        return resp.getData();
    }

    /**
     * Consulta histórico de tarifas ## **Funcionalidad** Consulta información de histórico de tarifas de un activo. El activo debe pertenecer a un
     * cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción
     * |-----|-----|-----|----- |id| path | Si |Id de activo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar el histórico de tarifas (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;HistoryResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<HistoryResponse> getHTarifaWithHttpInfo(String id) throws ApiException {
        com.squareup.okhttp.Call call = getHTarifaValidateBeforeCall(id, null, null);
        Type localVarReturnType = new TypeToken<HistoryResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta histórico de tarifas (asynchronously) ## **Funcionalidad** Consulta información de histórico de tarifas de un activo. El activo debe
     * pertenecer a un cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** ## | Parámetro| Tipo | Requerido | Descripción
     * |-----|-----|-----|----- |id| path | Si |Id de activo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar el histórico de tarifas (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getHTarifaAsync(String id, final ApiCallback<HistoryResponse> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = getHTarifaValidateBeforeCall(id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<HistoryResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for getUsage
     * 
     * @param id
     *            Id del activo para el que se va a consultar consumo (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de búsqueda del periodo de facturación formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin de búsqueda del periodo de facturación formato AAAA-MM-DD (optional)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call getUsageCall(String id, LocalDate iniDate, LocalDate endDate,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v2/assets/{id}/consumption".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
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
    private com.squareup.okhttp.Call getUsageValidateBeforeCall(String id, LocalDate iniDate, LocalDate endDate,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling getUsage(Async)");
        }

        com.squareup.okhttp.Call call = getUsageCall(id, iniDate, endDate, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Consulta consumo ## **Funcionalidad** Consulta información de consumo de un activo &lt;br&gt; ## **Parámetros** Información necesaria y
     * definición del intervalo de fechas de la consulta. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- |
     * ---------------- | --------------------- | ------------------------------------- | | id | path | Si | Id de activo | iniDate | query | No |
     * Fecha de inicio del intervalo | endDate | query | No | Fecha de fin del intervalo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar consumo (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de búsqueda del periodo de facturación formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin de búsqueda del periodo de facturación formato AAAA-MM-DD (optional)
     * @return UsageResponse
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public UsageResponse getUsage(String id, LocalDate iniDate, LocalDate endDate) throws ApiException {
        ApiResponse<UsageResponse> resp = getUsageWithHttpInfo(id, iniDate, endDate);
        return resp.getData();
    }

    /**
     * Consulta consumo ## **Funcionalidad** Consulta información de consumo de un activo &lt;br&gt; ## **Parámetros** Información necesaria y
     * definición del intervalo de fechas de la consulta. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- |
     * ---------------- | --------------------- | ------------------------------------- | | id | path | Si | Id de activo | iniDate | query | No |
     * Fecha de inicio del intervalo | endDate | query | No | Fecha de fin del intervalo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar consumo (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de búsqueda del periodo de facturación formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin de búsqueda del periodo de facturación formato AAAA-MM-DD (optional)
     * @return ApiResponse&lt;UsageResponse&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<UsageResponse> getUsageWithHttpInfo(String id, LocalDate iniDate, LocalDate endDate) throws ApiException {
        com.squareup.okhttp.Call call = getUsageValidateBeforeCall(id, iniDate, endDate, null, null);
        Type localVarReturnType = new TypeToken<UsageResponse>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Consulta consumo (asynchronously) ## **Funcionalidad** Consulta información de consumo de un activo &lt;br&gt; ## **Parámetros** Información
     * necesaria y definición del intervalo de fechas de la consulta. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- |
     * ---------------- | --------------------- | ------------------------------------- | | id | path | Si | Id de activo | iniDate | query | No |
     * Fecha de inicio del intervalo | endDate | query | No | Fecha de fin del intervalo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a consultar consumo (Id de 18 caracteres) (required)
     * @param iniDate
     *            Fecha de inicio de búsqueda del periodo de facturación formato AAAA-MM-DD (optional)
     * @param endDate
     *            Fecha de fin de búsqueda del periodo de facturación formato AAAA-MM-DD (optional)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call getUsageAsync(String id, LocalDate iniDate, LocalDate endDate, final ApiCallback<UsageResponse> callback)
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

        com.squareup.okhttp.Call call = getUsageValidateBeforeCall(id, iniDate, endDate, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<UsageResponse>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for patchBarringHistory
     * 
     * @param body
     *            # Id de barring, estado valido y descripción:
     * 
     *            - &#x60;roaming&#x60; - **disabled** &#x3D;&gt; Roaming Bloqueo - **calls-data-enabled** &#x3D;&gt; Roaming llamadas y datos
     * 
     *            - &#x60;outboundPremiumCalls&#x60; - **disabled** &#x3D;&gt; Llamadas salientes Premium bloqueo - **enabled** &#x3D;&gt; Llamadas
     *            salientes Premium habilitado
     * 
     *            - &#x60;outboundCalls&#x60; - **disabled** &#x3D;&gt; Llamadas salientes bloqueo - **international-calls-disabled** &#x3D;&gt;
     *            Llamadas salientes internacionales bloqueo - **enabled** &#x3D;&gt; Llamadas salientes todas habilitadas
     * 
     *            - &#x60;inboundCalls&#x60; - **disabled** &#x3D;&gt; Llamadas entrantes bloqueo - **enabled** &#x3D;&gt; Llamadas entrantes
     *            habilitado
     * 
     *            - &#x60;outboundSMSs&#x60; - **disabled** &#x3D;&gt; SMSs salientes bloqueo deshabilitado - **enabled** &#x3D;&gt; SMSs salientes
     *            bloqueo habilitado
     * 
     *            - &#x60;inboundSMSs&#x60; - **disabled** &#x3D;&gt; SMSs entrantes bloqueo deshabilitado - **enabled** &#x3D;&gt; SMSs entrantes
     *            bloqueo habilitado
     * 
     *            - &#x60;data&#x60; - **disabled** &#x3D;&gt; Servicio de datos bloqueo - **enabled** &#x3D;&gt; Servicio de datos habilitado
     * 
     *            - &#x60;premiumSMSs&#x60; - **disabled** &#x3D;&gt; SMSs Premium bloqueo - **enabled** &#x3D;&gt; SMSs Premium habilitado
     * 
     *            (required)
     * @param id
     *            Id del activo para el que se va a actualizar barrings (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call patchBarringHistoryCall(List<IdBarringsBody> body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/assets/{id}/barrings".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call patchBarringHistoryValidateBeforeCall(List<IdBarringsBody> body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling patchBarringHistory(Async)");
        }
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling patchBarringHistory(Async)");
        }

        com.squareup.okhttp.Call call = patchBarringHistoryCall(body, id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Actualiza estado de red ## **Funcionalidad** Actualización de estados de red de un activo. El activo debe pertenecer a un cliente de la cartera
     * de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria y parametrización de barrings. ## | Parámetro | Tipo |
     * Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si |
     * Id de activo | patchBarring | body | Si | Listado de barring: | - roaming | | | Itinerancia | - outboundPremiumCalls | | | Llamadas premium | -
     * outboundCalls | | | Llamadas salientes | - inboundCalls | | | Llamadas entrantes | - outboundSMSs | | | SMS salientes | - inboundSMSs | | | SMS
     * entrantes | - data | | | Servicio de datos | - premiumSMSs | | | SMS premium **Como probar este endpoint** Debido a que no existe integración
     * con otros sistemas desde el entorno de test, estas pruebas deben realizarse con el siguiente MSISDN, 633804855, para ello, vamos a realizar una
     * busqueda del activo del telefono indicado, &#x60;/assets?rowsPerPage&#x3D;5&amp;actualPage&#x3D;1&amp;phone&#x3D;633804855&#x60;, el id de
     * activo recuperado será el empleado en el test del endpoint &lt;br&gt;
     * 
     * @param body
     *            # Id de barring, estado valido y descripción:
     * 
     *            - &#x60;roaming&#x60; - **disabled** &#x3D;&gt; Roaming Bloqueo - **calls-data-enabled** &#x3D;&gt; Roaming llamadas y datos
     * 
     *            - &#x60;outboundPremiumCalls&#x60; - **disabled** &#x3D;&gt; Llamadas salientes Premium bloqueo - **enabled** &#x3D;&gt; Llamadas
     *            salientes Premium habilitado
     * 
     *            - &#x60;outboundCalls&#x60; - **disabled** &#x3D;&gt; Llamadas salientes bloqueo - **international-calls-disabled** &#x3D;&gt;
     *            Llamadas salientes internacionales bloqueo - **enabled** &#x3D;&gt; Llamadas salientes todas habilitadas
     * 
     *            - &#x60;inboundCalls&#x60; - **disabled** &#x3D;&gt; Llamadas entrantes bloqueo - **enabled** &#x3D;&gt; Llamadas entrantes
     *            habilitado
     * 
     *            - &#x60;outboundSMSs&#x60; - **disabled** &#x3D;&gt; SMSs salientes bloqueo deshabilitado - **enabled** &#x3D;&gt; SMSs salientes
     *            bloqueo habilitado
     * 
     *            - &#x60;inboundSMSs&#x60; - **disabled** &#x3D;&gt; SMSs entrantes bloqueo deshabilitado - **enabled** &#x3D;&gt; SMSs entrantes
     *            bloqueo habilitado
     * 
     *            - &#x60;data&#x60; - **disabled** &#x3D;&gt; Servicio de datos bloqueo - **enabled** &#x3D;&gt; Servicio de datos habilitado
     * 
     *            - &#x60;premiumSMSs&#x60; - **disabled** &#x3D;&gt; SMSs Premium bloqueo - **enabled** &#x3D;&gt; SMSs Premium habilitado
     * 
     *            (required)
     * @param id
     *            Id del activo para el que se va a actualizar barrings (Id de 18 caracteres) (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String patchBarringHistory(List<IdBarringsBody> body, String id) throws ApiException {
        ApiResponse<String> resp = patchBarringHistoryWithHttpInfo(body, id);
        return resp.getData();
    }

    /**
     * Actualiza estado de red ## **Funcionalidad** Actualización de estados de red de un activo. El activo debe pertenecer a un cliente de la cartera
     * de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria y parametrización de barrings. ## | Parámetro | Tipo |
     * Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si |
     * Id de activo | patchBarring | body | Si | Listado de barring: | - roaming | | | Itinerancia | - outboundPremiumCalls | | | Llamadas premium | -
     * outboundCalls | | | Llamadas salientes | - inboundCalls | | | Llamadas entrantes | - outboundSMSs | | | SMS salientes | - inboundSMSs | | | SMS
     * entrantes | - data | | | Servicio de datos | - premiumSMSs | | | SMS premium **Como probar este endpoint** Debido a que no existe integración
     * con otros sistemas desde el entorno de test, estas pruebas deben realizarse con el siguiente MSISDN, 633804855, para ello, vamos a realizar una
     * busqueda del activo del telefono indicado, &#x60;/assets?rowsPerPage&#x3D;5&amp;actualPage&#x3D;1&amp;phone&#x3D;633804855&#x60;, el id de
     * activo recuperado será el empleado en el test del endpoint &lt;br&gt;
     * 
     * @param body
     *            # Id de barring, estado valido y descripción:
     * 
     *            - &#x60;roaming&#x60; - **disabled** &#x3D;&gt; Roaming Bloqueo - **calls-data-enabled** &#x3D;&gt; Roaming llamadas y datos
     * 
     *            - &#x60;outboundPremiumCalls&#x60; - **disabled** &#x3D;&gt; Llamadas salientes Premium bloqueo - **enabled** &#x3D;&gt; Llamadas
     *            salientes Premium habilitado
     * 
     *            - &#x60;outboundCalls&#x60; - **disabled** &#x3D;&gt; Llamadas salientes bloqueo - **international-calls-disabled** &#x3D;&gt;
     *            Llamadas salientes internacionales bloqueo - **enabled** &#x3D;&gt; Llamadas salientes todas habilitadas
     * 
     *            - &#x60;inboundCalls&#x60; - **disabled** &#x3D;&gt; Llamadas entrantes bloqueo - **enabled** &#x3D;&gt; Llamadas entrantes
     *            habilitado
     * 
     *            - &#x60;outboundSMSs&#x60; - **disabled** &#x3D;&gt; SMSs salientes bloqueo deshabilitado - **enabled** &#x3D;&gt; SMSs salientes
     *            bloqueo habilitado
     * 
     *            - &#x60;inboundSMSs&#x60; - **disabled** &#x3D;&gt; SMSs entrantes bloqueo deshabilitado - **enabled** &#x3D;&gt; SMSs entrantes
     *            bloqueo habilitado
     * 
     *            - &#x60;data&#x60; - **disabled** &#x3D;&gt; Servicio de datos bloqueo - **enabled** &#x3D;&gt; Servicio de datos habilitado
     * 
     *            - &#x60;premiumSMSs&#x60; - **disabled** &#x3D;&gt; SMSs Premium bloqueo - **enabled** &#x3D;&gt; SMSs Premium habilitado
     * 
     *            (required)
     * @param id
     *            Id del activo para el que se va a actualizar barrings (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> patchBarringHistoryWithHttpInfo(List<IdBarringsBody> body, String id) throws ApiException {
        com.squareup.okhttp.Call call = patchBarringHistoryValidateBeforeCall(body, id, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Actualiza estado de red (asynchronously) ## **Funcionalidad** Actualización de estados de red de un activo. El activo debe pertenecer a un
     * cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria y parametrización de barrings. ## |
     * Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- |
     * | id | path | Si | Id de activo | patchBarring | body | Si | Listado de barring: | - roaming | | | Itinerancia | - outboundPremiumCalls | | |
     * Llamadas premium | - outboundCalls | | | Llamadas salientes | - inboundCalls | | | Llamadas entrantes | - outboundSMSs | | | SMS salientes | -
     * inboundSMSs | | | SMS entrantes | - data | | | Servicio de datos | - premiumSMSs | | | SMS premium **Como probar este endpoint** Debido a que
     * no existe integración con otros sistemas desde el entorno de test, estas pruebas deben realizarse con el siguiente MSISDN, 633804855, para
     * ello, vamos a realizar una busqueda del activo del telefono indicado,
     * &#x60;/assets?rowsPerPage&#x3D;5&amp;actualPage&#x3D;1&amp;phone&#x3D;633804855&#x60;, el id de activo recuperado será el empleado en el test
     * del endpoint &lt;br&gt;
     * 
     * @param body
     *            # Id de barring, estado valido y descripción:
     * 
     *            - &#x60;roaming&#x60; - **disabled** &#x3D;&gt; Roaming Bloqueo - **calls-data-enabled** &#x3D;&gt; Roaming llamadas y datos
     * 
     *            - &#x60;outboundPremiumCalls&#x60; - **disabled** &#x3D;&gt; Llamadas salientes Premium bloqueo - **enabled** &#x3D;&gt; Llamadas
     *            salientes Premium habilitado
     * 
     *            - &#x60;outboundCalls&#x60; - **disabled** &#x3D;&gt; Llamadas salientes bloqueo - **international-calls-disabled** &#x3D;&gt;
     *            Llamadas salientes internacionales bloqueo - **enabled** &#x3D;&gt; Llamadas salientes todas habilitadas
     * 
     *            - &#x60;inboundCalls&#x60; - **disabled** &#x3D;&gt; Llamadas entrantes bloqueo - **enabled** &#x3D;&gt; Llamadas entrantes
     *            habilitado
     * 
     *            - &#x60;outboundSMSs&#x60; - **disabled** &#x3D;&gt; SMSs salientes bloqueo deshabilitado - **enabled** &#x3D;&gt; SMSs salientes
     *            bloqueo habilitado
     * 
     *            - &#x60;inboundSMSs&#x60; - **disabled** &#x3D;&gt; SMSs entrantes bloqueo deshabilitado - **enabled** &#x3D;&gt; SMSs entrantes
     *            bloqueo habilitado
     * 
     *            - &#x60;data&#x60; - **disabled** &#x3D;&gt; Servicio de datos bloqueo - **enabled** &#x3D;&gt; Servicio de datos habilitado
     * 
     *            - &#x60;premiumSMSs&#x60; - **disabled** &#x3D;&gt; SMSs Premium bloqueo - **enabled** &#x3D;&gt; SMSs Premium habilitado
     * 
     *            (required)
     * @param id
     *            Id del activo para el que se va a actualizar barrings (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call patchBarringHistoryAsync(List<IdBarringsBody> body, String id, final ApiCallback<String> callback)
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

        com.squareup.okhttp.Call call = patchBarringHistoryValidateBeforeCall(body, id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for patchCallFwd
     * 
     * @param body
     *            # Id de desvío, número de teléfono destino del desvío valido (activar servicio) o &quot;0&quot; (desactivar servicio), y
     *            descripción:
     * 
     *            - &#x60;unconditional&#x60; - **0** &#x3D;&gt; Desvío incondicional desactivado - **612345678** &#x3D;&gt; Desvío incondicional
     *            activado
     * 
     *            - &#x60;busy&#x60; - **0** &#x3D;&gt; Desvío por ocupado desactivado - **612345678** &#x3D;&gt; Desvío por ocupado activado
     * 
     *            - &#x60;nonReachable&#x60; - **0** &#x3D;&gt; Desvío por inalcanzable desactivado - **612345678** &#x3D;&gt; Desvío por inalcanzable
     *            activado
     * 
     *            - &#x60;nonReply&#x60; - **0** &#x3D;&gt; Desvío por no respuesta desactivado - **612345678** &#x3D;&gt; Desvío por no respuesta
     *            activado
     * 
     *            - &#x60;voiceMail&#x60; - **0** &#x3D;&gt; Desvío a buzón de voz desactivado - **SF-VOICEMAIL** &#x3D;&gt; Desvío a buzón de voz
     *            activado
     * 
     *            (required)
     * @param id
     *            Id del activo para el que se va a actualizar desvío de llamadas (Id de 18 caracteres) (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call patchCallFwdCall(List<IdCallforwardingBody> body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = body;

        // create path and map variables
        String localVarPath = "/v1/assets/{id}/call-forwarding".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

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
    private com.squareup.okhttp.Call patchCallFwdValidateBeforeCall(List<IdCallforwardingBody> body, String id,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new ApiException("Missing the required parameter 'body' when calling patchCallFwd(Async)");
        }
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling patchCallFwd(Async)");
        }

        com.squareup.okhttp.Call call = patchCallFwdCall(body, id, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Actualiza desvío de llamadas ## **Funcionalidad** Actualización de desvíos de llamadas de un activo. El activo debe pertenecer a un cliente de
     * la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria y parametrización de desvíos. ## | Parámetro | Tipo
     * | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si
     * | Id de activo | patchCallFwd | body | Si | Listado de desvíos: | - unconditional | | | Incondicional | - busy | | | Ocupado | - nonReachable |
     * | | Sin cobertura | - nonReply | | | Sin respuesta | - voiceMail | | | Buzón de voz &lt;br&gt;
     * 
     * @param body
     *            # Id de desvío, número de teléfono destino del desvío valido (activar servicio) o &quot;0&quot; (desactivar servicio), y
     *            descripción:
     * 
     *            - &#x60;unconditional&#x60; - **0** &#x3D;&gt; Desvío incondicional desactivado - **612345678** &#x3D;&gt; Desvío incondicional
     *            activado
     * 
     *            - &#x60;busy&#x60; - **0** &#x3D;&gt; Desvío por ocupado desactivado - **612345678** &#x3D;&gt; Desvío por ocupado activado
     * 
     *            - &#x60;nonReachable&#x60; - **0** &#x3D;&gt; Desvío por inalcanzable desactivado - **612345678** &#x3D;&gt; Desvío por inalcanzable
     *            activado
     * 
     *            - &#x60;nonReply&#x60; - **0** &#x3D;&gt; Desvío por no respuesta desactivado - **612345678** &#x3D;&gt; Desvío por no respuesta
     *            activado
     * 
     *            - &#x60;voiceMail&#x60; - **0** &#x3D;&gt; Desvío a buzón de voz desactivado - **SF-VOICEMAIL** &#x3D;&gt; Desvío a buzón de voz
     *            activado
     * 
     *            (required)
     * @param id
     *            Id del activo para el que se va a actualizar desvío de llamadas (Id de 18 caracteres) (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String patchCallFwd(List<IdCallforwardingBody> body, String id) throws ApiException {
        ApiResponse<String> resp = patchCallFwdWithHttpInfo(body, id);
        return resp.getData();
    }

    /**
     * Actualiza desvío de llamadas ## **Funcionalidad** Actualización de desvíos de llamadas de un activo. El activo debe pertenecer a un cliente de
     * la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria y parametrización de desvíos. ## | Parámetro | Tipo
     * | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si
     * | Id de activo | patchCallFwd | body | Si | Listado de desvíos: | - unconditional | | | Incondicional | - busy | | | Ocupado | - nonReachable |
     * | | Sin cobertura | - nonReply | | | Sin respuesta | - voiceMail | | | Buzón de voz &lt;br&gt;
     * 
     * @param body
     *            # Id de desvío, número de teléfono destino del desvío valido (activar servicio) o &quot;0&quot; (desactivar servicio), y
     *            descripción:
     * 
     *            - &#x60;unconditional&#x60; - **0** &#x3D;&gt; Desvío incondicional desactivado - **612345678** &#x3D;&gt; Desvío incondicional
     *            activado
     * 
     *            - &#x60;busy&#x60; - **0** &#x3D;&gt; Desvío por ocupado desactivado - **612345678** &#x3D;&gt; Desvío por ocupado activado
     * 
     *            - &#x60;nonReachable&#x60; - **0** &#x3D;&gt; Desvío por inalcanzable desactivado - **612345678** &#x3D;&gt; Desvío por inalcanzable
     *            activado
     * 
     *            - &#x60;nonReply&#x60; - **0** &#x3D;&gt; Desvío por no respuesta desactivado - **612345678** &#x3D;&gt; Desvío por no respuesta
     *            activado
     * 
     *            - &#x60;voiceMail&#x60; - **0** &#x3D;&gt; Desvío a buzón de voz desactivado - **SF-VOICEMAIL** &#x3D;&gt; Desvío a buzón de voz
     *            activado
     * 
     *            (required)
     * @param id
     *            Id del activo para el que se va a actualizar desvío de llamadas (Id de 18 caracteres) (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> patchCallFwdWithHttpInfo(List<IdCallforwardingBody> body, String id) throws ApiException {
        com.squareup.okhttp.Call call = patchCallFwdValidateBeforeCall(body, id, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Actualiza desvío de llamadas (asynchronously) ## **Funcionalidad** Actualización de desvíos de llamadas de un activo. El activo debe pertenecer
     * a un cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria y parametrización de desvíos. ## |
     * Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- |
     * | id | path | Si | Id de activo | patchCallFwd | body | Si | Listado de desvíos: | - unconditional | | | Incondicional | - busy | | | Ocupado |
     * - nonReachable | | | Sin cobertura | - nonReply | | | Sin respuesta | - voiceMail | | | Buzón de voz &lt;br&gt;
     * 
     * @param body
     *            # Id de desvío, número de teléfono destino del desvío valido (activar servicio) o &quot;0&quot; (desactivar servicio), y
     *            descripción:
     * 
     *            - &#x60;unconditional&#x60; - **0** &#x3D;&gt; Desvío incondicional desactivado - **612345678** &#x3D;&gt; Desvío incondicional
     *            activado
     * 
     *            - &#x60;busy&#x60; - **0** &#x3D;&gt; Desvío por ocupado desactivado - **612345678** &#x3D;&gt; Desvío por ocupado activado
     * 
     *            - &#x60;nonReachable&#x60; - **0** &#x3D;&gt; Desvío por inalcanzable desactivado - **612345678** &#x3D;&gt; Desvío por inalcanzable
     *            activado
     * 
     *            - &#x60;nonReply&#x60; - **0** &#x3D;&gt; Desvío por no respuesta desactivado - **612345678** &#x3D;&gt; Desvío por no respuesta
     *            activado
     * 
     *            - &#x60;voiceMail&#x60; - **0** &#x3D;&gt; Desvío a buzón de voz desactivado - **SF-VOICEMAIL** &#x3D;&gt; Desvío a buzón de voz
     *            activado
     * 
     *            (required)
     * @param id
     *            Id del activo para el que se va a actualizar desvío de llamadas (Id de 18 caracteres) (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call patchCallFwdAsync(List<IdCallforwardingBody> body, String id, final ApiCallback<String> callback)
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

        com.squareup.okhttp.Call call = patchCallFwdValidateBeforeCall(body, id, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for patchCompProfile
     * 
     * @param id
     *            Id del activo para el que se va a actualizar barrings (Id de 18 caracteres) (required)
     * @param newConsum
     *            Porcentaje de nuevo consumo (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call patchCompProfileCall(String id, String newConsum, final ProgressResponseBody.ProgressListener progressListener,
            final ProgressRequestBody.ProgressRequestListener progressRequestListener) throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/assets/{id}/consumption-profile".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        if (newConsum != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("newConsum", newConsum));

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
    private com.squareup.okhttp.Call patchCompProfileValidateBeforeCall(String id, String newConsum,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling patchCompProfile(Async)");
        }
        // verify the required parameter 'newConsum' is set
        if (newConsum == null) {
            throw new ApiException("Missing the required parameter 'newConsum' when calling patchCompProfile(Async)");
        }

        com.squareup.okhttp.Call call = patchCompProfileCall(id, newConsum, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Actualiza perfil de consumo línea compartida ## **Funcionalidad** Modificación porcentaje de consumo de un activo. El activo debe pertenecer a
     * un cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria. Parámetros: ## | Parámetro | Tipo |
     * Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si |
     * Id de activo | newConsum | query | Si | Porcentaje de consumo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a actualizar barrings (Id de 18 caracteres) (required)
     * @param newConsum
     *            Porcentaje de nuevo consumo (required)
     * @return String
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public String patchCompProfile(String id, String newConsum) throws ApiException {
        ApiResponse<String> resp = patchCompProfileWithHttpInfo(id, newConsum);
        return resp.getData();
    }

    /**
     * Actualiza perfil de consumo línea compartida ## **Funcionalidad** Modificación porcentaje de consumo de un activo. El activo debe pertenecer a
     * un cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria. Parámetros: ## | Parámetro | Tipo |
     * Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- | | id | path | Si |
     * Id de activo | newConsum | query | Si | Porcentaje de consumo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a actualizar barrings (Id de 18 caracteres) (required)
     * @param newConsum
     *            Porcentaje de nuevo consumo (required)
     * @return ApiResponse&lt;String&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<String> patchCompProfileWithHttpInfo(String id, String newConsum) throws ApiException {
        com.squareup.okhttp.Call call = patchCompProfileValidateBeforeCall(id, newConsum, null, null);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        return apiClient.execute(call, localVarReturnType);
    }

    /**
     * Actualiza perfil de consumo línea compartida (asynchronously) ## **Funcionalidad** Modificación porcentaje de consumo de un activo. El activo
     * debe pertenecer a un cliente de la cartera de clientes del Cableoperador &lt;br&gt; ## **Parámetros** Información necesaria. Parámetros: ## |
     * Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- | --------------------- | ------------------------------------- |
     * | id | path | Si | Id de activo | newConsum | query | Si | Porcentaje de consumo &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a actualizar barrings (Id de 18 caracteres) (required)
     * @param newConsum
     *            Porcentaje de nuevo consumo (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call patchCompProfileAsync(String id, String newConsum, final ApiCallback<String> callback) throws ApiException {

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

        com.squareup.okhttp.Call call = patchCompProfileValidateBeforeCall(id, newConsum, progressListener, progressRequestListener);
        Type localVarReturnType = new TypeToken<String>() {
        }.getType();
        apiClient.executeAsync(call, localVarReturnType, callback);
        return call;
    }

    /**
     * Build call for switchBonus
     * 
     * @param id
     *            Id del activo para el que se va a realizar la petición (Id de 18 caracteres) (required)
     * @param targetConsumption
     *            Porcentaje de consumo (required)
     * @param idBond
     *            Id de activo del bono compartido (required)
     * @param progressListener
     *            Progress listener
     * @param progressRequestListener
     *            Progress request listener
     * @return Call to execute
     * @throws ApiException
     *             If fail to serialize the request body object
     */
    public com.squareup.okhttp.Call switchBonusCall(String id, String targetConsumption, String idBond,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/assets/{id}/switch-bonus".replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        if (targetConsumption != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("targetConsumption", targetConsumption));
        if (idBond != null)
            localVarQueryParams.addAll(apiClient.parameterToPair("idBond", idBond));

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
    private com.squareup.okhttp.Call switchBonusValidateBeforeCall(String id, String targetConsumption, String idBond,
            final ProgressResponseBody.ProgressListener progressListener, final ProgressRequestBody.ProgressRequestListener progressRequestListener)
            throws ApiException {
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new ApiException("Missing the required parameter 'id' when calling switchBonus(Async)");
        }
        // verify the required parameter 'targetConsumption' is set
        if (targetConsumption == null) {
            throw new ApiException("Missing the required parameter 'targetConsumption' when calling switchBonus(Async)");
        }
        // verify the required parameter 'idBond' is set
        if (idBond == null) {
            throw new ApiException("Missing the required parameter 'idBond' when calling switchBonus(Async)");
        }

        com.squareup.okhttp.Call call = switchBonusCall(id, targetConsumption, idBond, progressListener, progressRequestListener);
        return call;

    }

    /**
     * Mover línea compartida entre bonos ## **Funcionalidad** Solicitud de cambio de línea entre bonos &lt;br&gt; ## **Parámetros** Información
     * necesaria de la operación. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de activo | targetConsumption | query | Si | Porcentaje
     * de consumo | idBond | query | Si | Id del bono &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a realizar la petición (Id de 18 caracteres) (required)
     * @param targetConsumption
     *            Porcentaje de consumo (required)
     * @param idBond
     *            Id de activo del bono compartido (required)
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public void switchBonus(String id, String targetConsumption, String idBond) throws ApiException {
        switchBonusWithHttpInfo(id, targetConsumption, idBond);
    }

    /**
     * Mover línea compartida entre bonos ## **Funcionalidad** Solicitud de cambio de línea entre bonos &lt;br&gt; ## **Parámetros** Información
     * necesaria de la operación. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de activo | targetConsumption | query | Si | Porcentaje
     * de consumo | idBond | query | Si | Id del bono &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a realizar la petición (Id de 18 caracteres) (required)
     * @param targetConsumption
     *            Porcentaje de consumo (required)
     * @param idBond
     *            Id de activo del bono compartido (required)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException
     *             If fail to call the API, e.g. server error or cannot deserialize the response body
     */
    public ApiResponse<Void> switchBonusWithHttpInfo(String id, String targetConsumption, String idBond) throws ApiException {
        com.squareup.okhttp.Call call = switchBonusValidateBeforeCall(id, targetConsumption, idBond, null, null);
        return apiClient.execute(call);
    }

    /**
     * Mover línea compartida entre bonos (asynchronously) ## **Funcionalidad** Solicitud de cambio de línea entre bonos &lt;br&gt; ## **Parámetros**
     * Información necesaria de la operación. Parámetros: ## | Parámetro | Tipo | Requerido | Descripción | | ----------- | ---------------- |
     * --------------------- | ------------------------------------- | | id | path | Si | Id de activo | targetConsumption | query | Si | Porcentaje
     * de consumo | idBond | query | Si | Id del bono &lt;br&gt;
     * 
     * @param id
     *            Id del activo para el que se va a realizar la petición (Id de 18 caracteres) (required)
     * @param targetConsumption
     *            Porcentaje de consumo (required)
     * @param idBond
     *            Id de activo del bono compartido (required)
     * @param callback
     *            The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException
     *             If fail to process the API call, e.g. serializing the request body object
     */
    public com.squareup.okhttp.Call switchBonusAsync(String id, String targetConsumption, String idBond, final ApiCallback<Void> callback)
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

        com.squareup.okhttp.Call call = switchBonusValidateBeforeCall(id, targetConsumption, idBond, progressListener, progressRequestListener);
        apiClient.executeAsync(call, callback);
        return call;
    }
}
