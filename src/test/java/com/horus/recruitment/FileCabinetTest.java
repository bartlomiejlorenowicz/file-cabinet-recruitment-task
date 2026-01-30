package com.horus.recruitment;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class FileCabinetTest {

    static class SimpleFolder implements Folder {
        private final String name;
        private final String size;

        public SimpleFolder(String name, String size) {
            this.name = name;
            this.size = size;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public String getSize() {
            return size;
        }
    }

    static class ComplexFolder extends SimpleFolder implements MultiFolder {
        private final List<Folder> folders;

        public ComplexFolder(String name, String size, List<Folder> folders) {
            super(name, size);
            this.folders = folders;
        }

        @Override
        public List<Folder> getFolders() {
            return folders;
        }
    }

    @Test
    public void shouldFindFolderByNameInNestedStructure() {
        Folder folderC = new SimpleFolder("C", "SMALL");
        Folder folderB = new ComplexFolder("B", "MEDIUM", List.of(folderC));
        Folder folderA = new SimpleFolder("A", "SMALL");

        FileCabinet cabinet = new FileCabinet(List.of(folderA, folderB));

        assertTrue(cabinet.findFolderByName("C").isPresent());
        assertEquals("C", cabinet.findFolderByName("C").get().getName());
    }

    @Test
    public void shouldFindAllFoldersBySize() {
        Folder folderC = new SimpleFolder("C", "SMALL");
        Folder folderB = new ComplexFolder("B", "MEDIUM", List.of(folderC));
        Folder folderA = new SimpleFolder("A", "SMALL");

        FileCabinet cabinet = new FileCabinet(List.of(folderA, folderB));

        List<Folder> smallFolders = cabinet.findFoldersBySize("SMALL");

        assertEquals(2, smallFolders.size());
    }

    @Test
    public void shouldCountAllFoldersIncludingNestedOnes() {
        Folder folderC = new SimpleFolder("C", "SMALL");
        Folder folderB = new ComplexFolder("B", "MEDIUM", List.of(folderC));
        Folder folderA = new SimpleFolder("A", "SMALL");

        FileCabinet cabinet = new FileCabinet(List.of(folderA, folderB));

        assertEquals(3, cabinet.count());
    }

    @Test(expected = NullPointerException.class)
    public void shouldThrowExceptionWhenNameIsNull() {
        FileCabinet cabinet = new FileCabinet(List.of());
        cabinet.findFolderByName(null);
    }
}
