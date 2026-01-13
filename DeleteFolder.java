package com.document360.tasks;

import com.document360.utils.ApiClient;
import com.document360.utils.LoggerUtil;

import java.net.http.HttpResponse;

public class DeleteFolder {

    public static void execute(String folderId) throws Exception {

        HttpResponse<String> response =
                ApiClient.sendRequest(
                        "DELETE",
                        "/Drive/Folders/" + folderId,
                        null
                );

        LoggerUtil.logger.info("DELETE Status: " + response.statusCode());
        LoggerUtil.logger.info("Response Body: " + response.body());
    }
}
