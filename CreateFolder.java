package com.document360.tasks;

import com.document360.config.Config;
import com.document360.utils.ApiClient;
import com.document360.utils.LoggerUtil;

import java.net.http.HttpResponse;

public class CreateFolder {

    public static String execute(String folderName) throws Exception {

        String body = "{"
                + "\"title\":\"" + folderName + "\","
                + "\"userId\":\"" + Config.USER_ID + "\""
                + "}";

        HttpResponse<String> response =
                ApiClient.sendRequest("POST", "/Drive/Folders", body);

        LoggerUtil.logger.info("POST Status: " + response.statusCode());
        LoggerUtil.logger.info("Response Body: " + response.body());

        return response.body();
    }
}
