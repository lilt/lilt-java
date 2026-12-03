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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import com.lilt.client.ApiClient;
import com.lilt.client.ApiException;
import com.lilt.client.api.DocumentsApi;
import com.lilt.client.api.FilesApi;
import com.lilt.client.api.JobsApi;
import com.lilt.client.api.LanguagesApi;
import com.lilt.client.api.MemoriesApi;
import com.lilt.client.api.ProjectsApi;
import com.lilt.client.model.LanguagesResponse;
import com.lilt.client.model.Memory;
import com.lilt.client.model.MemoryCreateParameters;
import com.lilt.client.model.Project;
import com.lilt.client.model.ProjectCreateParameters;
import com.lilt.client.model.TranslationMemoryEntry;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import org.junit.Test;

/**
 * Calls through the SDK's public API classes against the Prism mock. Each test
 * asserts the call succeeds (Prism accepted the request) and the response was
 * deserialised into the SDK's model type.
 */
public class ApiContractTest extends ContractTestBase {

  // GET, no parameters, BasicAuth.
  @Test
  public void getLanguages() throws Exception {
    LanguagesResponse result = new LanguagesApi(basicAuthClient()).getLanguages();
    assertNotNull(result);
  }

  // GET list with query parameters, legacy ApiKeyAuth.
  @Test
  public void retrieveAllJobsWithQueryParameters() throws Exception {
    List<com.lilt.client.model.Job> jobs =
        new JobsApi(apiKeyClient()).retrieveAllJobs(false, false, 0, 10);
    assertNotNull(jobs);
  }

  // GET with query parameters, BasicAuth.
  @Test
  public void queryMemory() throws Exception {
    List<TranslationMemoryEntry> entries =
        new MemoriesApi(basicAuthClient()).queryMemory(1, "hello", 5);
    assertNotNull(entries);
  }

  // GET list with filters, ApiKeyAuth.
  @Test
  public void getProjects() throws Exception {
    List<Project> projects =
        new ProjectsApi(apiKeyClient()).getProjects(null, "en", "fr", null, null, null, null, null);
    assertNotNull(projects);
  }

  // POST with a JSON body, BasicAuth.
  @Test
  public void createMemory() throws Exception {
    MemoryCreateParameters body =
        new MemoryCreateParameters().name("contract test memory").srclang("en").trglang("fr");
    Memory memory = new MemoriesApi(basicAuthClient()).createMemory(body);
    assertNotNull(memory);
  }

  // POST with a JSON body, ApiKeyAuth.
  @Test
  public void createProject() throws Exception {
    ProjectCreateParameters body = new ProjectCreateParameters().name("contract test project").memoryId(1);
    Project project = new ProjectsApi(apiKeyClient()).createProject(body);
    assertNotNull(project);
  }

  // File upload (application/octet-stream body with query parameters), BasicAuth.
  @Test
  public void uploadDocument() throws Exception {
    File file = tempFile();
    assertNotNull(
        new DocumentsApi(basicAuthClient())
            .uploadDocument("contract.txt", 1, file, null, null, null, null, null));
  }

  // File upload, ApiKeyAuth.
  @Test
  public void uploadFile() throws Exception {
    File file = tempFile();
    assertNotNull(
        new FilesApi(apiKeyClient()).uploadFile("contract.txt", file, null, null, 1, null, null));
  }

  // DELETE, BasicAuth.
  @Test
  public void deleteMemory() throws Exception {
    assertNotNull(new MemoriesApi(basicAuthClient()).deleteMemory(1));
  }

  // DELETE, ApiKeyAuth.
  @Test
  public void deleteProject() throws Exception {
    assertNotNull(new ProjectsApi(apiKeyClient()).deleteProject(1));
  }

  // Prism enforces the security scheme: a call without credentials is rejected.
  @Test
  public void callWithoutCredentialsIsRejected() throws Exception {
    ApiClient client = new ApiClient();
    client.setBasePath(PRISM_URL);
    try {
      new LanguagesApi(client).getLanguages();
      fail("expected 401 without credentials");
    } catch (ApiException e) {
      assertEquals(401, e.getCode());
    }
  }

  private static File tempFile() throws Exception {
    File file = File.createTempFile("contract", ".txt");
    file.deleteOnExit();
    Files.write(file.toPath(), "Hello world".getBytes(StandardCharsets.UTF_8));
    assertTrue(file.length() > 0);
    return file;
  }
}
