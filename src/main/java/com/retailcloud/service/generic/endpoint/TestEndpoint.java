package com.retailcloud.service.generic.endpoint;

import com.retailcloud.platform.sdk.commons.Utils;
import com.retailcloud.platform.sdk.model.alert.GenericAlertModel;
import com.retailcloud.platform.sdk.model.catalog.item.Item;
import com.retailcloud.platform.sdk.service.intercom.MessagingIntercom;
import com.retailcloud.platform.sdk.streaming.constants.PlatformVersionEnum;
import com.retailcloud.platform.sdk.streaming.constants.SourceAppEnum;
import com.retailcloud.platform.sdk.streaming.constants.SourceService;
import com.retailcloud.platform.sdk.streaming.model.events.Event;
import com.retailcloud.platform.sdk.streaming.model.events.EventTypeEnum;
import com.retailcloud.platform.sdk.streaming.model.restoration.DataRestorationRequest;
import com.retailcloud.platform.sdk.streaming.service.streams.EventStreaming;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.ZonedDateTime;
import java.util.ArrayList;

@RestController
@RequestMapping()
public class TestEndpoint {

    @GetMapping("/ping")
    ResponseEntity<String> pingPong() throws Exception{
        return ResponseEntity.ok("Pong");

    }

}


