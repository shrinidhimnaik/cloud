package com.nidhi.distributedstorage.utils;

public final class StorageConstants {

    private StorageConstants(){}

    public static final String REPLICATION="replication";
    public static final String LOAD_BALANCING="load_balancing";

    public static final String UPLOADED="UPLOADED";
    public static final String FAILED="FAILED";
    public static final String NOT_HEALTHY="NOT_HEALTHY";

    public static final String FILE_EMPTY="File is empty";

    public static final String FILE_NOT_FOUND="File not found";

    public static final String UNAUTHORIZED="Unauthorized";

    public static final String IN_TRASH="IN_TRASH";

    public static final int DEFAULT_TRASH_RETENTION_DAYS=30;

    public static final String FILE_ALREADY_IN_TRASH="File is already in trash";

    public static final String FILE_NOT_IN_TRASH="File is not in trash";

    public static final String TRASH_ENTRY_NOT_FOUND="Trash entry not found";
}