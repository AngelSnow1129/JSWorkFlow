package com.tencent.aipinyin.core.database;

public interface TransactionCallback {

    void handleEvent(Transaction transaction);

}
