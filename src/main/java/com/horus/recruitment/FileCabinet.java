package com.horus.recruitment;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

public class FileCabinet implements Cabinet {

    private final List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = Objects.requireNonNull(folders);
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        Objects.requireNonNull(name);
        return streamAll()
                .filter(folder -> name.equals(folder.getName()))
                .findAny();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        Objects.requireNonNull(size);
        return streamAll()
                .filter(folder -> size.equals(folder.getSize()))
                .toList();
    }

    @Override
    public int count() {
        return (int) streamAll().count();
    }

    private Stream<Folder> flatten(Folder folder) {
        if (folder instanceof MultiFolder multiFolder) {
            return Stream.concat(
                    Stream.of(folder),
                    multiFolder.getFolders().stream().flatMap(this::flatten)
            );
        }
        return Stream.of(folder);
    }

    private Stream<Folder> streamAll() {
        return folders.stream().flatMap(this::flatten);
    }
}
