package com.document360.tasks;

import com.document360.config.Config;
import com.document360.utils.ApiClient;
import com.document360.utils.LoggerUtil;

import java.net.http.HttpResponse;

public class UpdateFolder {

    public static void execute(String folderId, String newName) throws Exception {

        String body = "{"
                + "\"title\":\"" + newName + "\","
                + "\"userId\":\"" + Config.USER_ID + "\""
                + "}";

        HttpResponse<String> response =
                ApiClient.sendRequest(
                        "PUT",
                        "/Drive/Folders/" + folderId,
                        body
                );

        LoggerUtil.logger.info("PUT Status: " + response.statusCode());
        LoggerUtil.logger.info("Response Body: " + response.body());
    }
}
