package com.bnhs.portal;

import com.bnhs.portal.service.FileStorageService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.mock.web.MockMultipartFile;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class FileStorageServiceTest {
    @TempDir Path temp;

    @Test void privateDocumentsAreStoredOutsidePublicUploadPath() throws Exception {
        FileStorageService storage = new FileStorageService(temp.resolve("public").toString());
        MockMultipartFile file = new MockMultipartFile("document", "requirements.pdf", "application/pdf", "%PDF-test".getBytes());
        String stored = storage.storePrivate(file);
        assertNotNull(stored);
        assertTrue(storage.privateFile(stored).startsWith(temp.resolve("private-documents")));
        assertTrue(java.nio.file.Files.exists(storage.privateFile(stored)));
        assertFalse(stored.startsWith("/uploads/"));
    }

    @Test void privateDocumentRejectsUnsupportedExtension() {
        FileStorageService storage = new FileStorageService(temp.resolve("public").toString());
        MockMultipartFile file = new MockMultipartFile("document", "payload.exe", "application/octet-stream", new byte[]{1,2,3});
        assertThrows(IllegalArgumentException.class, () -> storage.storePrivate(file));
    }

    @Test void publicMediaUsesRandomizedPublicPath() throws Exception {
        FileStorageService storage = new FileStorageService(temp.resolve("public").toString());
        MockMultipartFile file = new MockMultipartFile("media", "school.jpg", "image/jpeg", new byte[]{1,2,3});
        String stored = storage.store(file, true);
        assertTrue(stored.startsWith("/uploads/"));
        assertFalse(stored.endsWith("school.jpg"));
    }
}
