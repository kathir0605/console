package com.document360.tasks;

import com.document360.utils.ApiClient;
import com.document360.utils.LoggerUtil;

import java.net.http.HttpResponse;

public class GetFolders {

    public static void execute() throws Exception {
        HttpResponse<String> response =
                ApiClient.sendRequest("GET", "/Drive/Folders", null);

        LoggerUtil.logger.info("GET /Drive/Folders Status: " + response.statusCode());
        LoggerUtil.logger.info("Response Body: " + response.body());
    }
}
