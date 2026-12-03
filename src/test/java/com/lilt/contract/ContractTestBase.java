package com.lilt.contract;

/*-
 * #%L
 * com.lilt.client:lilt-java
 * %%
 * Copyright (C) 2015 - 2026 Lilt
 * %%
 * Lilt Client Library License – Source Supplied, Permissive, Attribution, Noncommercial
 * 
 * THE LILT CLIENT LIBRARY SOFTWARE OR WORK (AS DEFINED BELOW) IS PROVIDED UNDER
 * THE TERMS OF THIS ("LICENSE"). THE WORK IS PROTECTED BY COPYRIGHT AND/OR OTHER
 * APPLICABLE LAW. ANY USE OF THE WORK OTHER THAN AS AUTHORIZED UNDER THIS LICENSE
 * OR COPYRIGHT LAW IS PROHIBITED. BY EXERCISING ANY RIGHTS TO THE WORK PROVIDED
 * HERE, YOU ACCEPT AND AGREE TO BE BOUND BY THE TERMS OF THIS LICENSE. TO THE
 * EXTENT THIS LICENSE MAY BE CONSIDERED TO BE A CONTRACT, THE LICENSOR GRANTS YOU
 * THE RIGHTS CONTAINED HERE IN CONSIDERATION OF YOUR ACCEPTANCE OF SUCH TERMS AND
 * CONDITIONS.
 * #L%
 */

import static org.junit.Assert.fail;

import com.lilt.client.ApiClient;
import com.lilt.client.auth.ApiKeyAuth;
import com.lilt.client.auth.HttpBasicAuth;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import org.junit.BeforeClass;

/**
 * Base class for contract tests: SDK calls against a Prism mock server built from
 * spec/openapi-bundled.yaml. Prism checks each request (path, parameters, body,
 * Authorization header) against the spec, so a wrong request fails the test.
 *
 * <p>Start Prism before Maven (see AGENTS.md):
 * npx --yes @stoplight/prism-cli@5.14.2 mock spec/openapi-bundled.yaml -p 4010
 */
public abstract class ContractTestBase {

  protected static final String PRISM_URL =
      System.getProperty("prism.url", System.getenv().getOrDefault("PRISM_URL", "http://localhost:4010"));

  @BeforeClass
  public static void prismMustBeRunning() {
    URI uri = URI.create(PRISM_URL);
    try (Socket socket = new Socket()) {
      socket.connect(new InetSocketAddress(uri.getHost(), uri.getPort()), 2000);
    } catch (Exception e) {
      fail(
          "Prism mock server is not reachable at "
              + PRISM_URL
              + ". Start it first: npx --yes @stoplight/prism-cli@5.14.2 mock spec/openapi-bundled.yaml -p 4010");
    }
  }

  /** A client that authenticates with HTTP Basic (key as username and password). */
  protected static ApiClient basicAuthClient() {
    ApiClient client = new ApiClient();
    client.setBasePath(PRISM_URL);
    HttpBasicAuth basic = (HttpBasicAuth) client.getAuthentication("BasicAuth");
    basic.setUsername("test-key");
    basic.setPassword("test-key");
    return client;
  }

  /** A client configured the legacy way, through ApiKeyAuth. */
  protected static ApiClient apiKeyClient() {
    ApiClient client = new ApiClient();
    client.setBasePath(PRISM_URL);
    ((ApiKeyAuth) client.getAuthentication("ApiKeyAuth")).setApiKey("test-key");
    return client;
  }
}
