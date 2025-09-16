package com.retailcloud.service.generic.commons.environment;

import com.retailcloud.platform.sdk.streaming.constants.Consumer;
import com.retailcloud.platform.sdk.streaming.constants.Environment;
import com.retailcloud.platform.sdk.streaming.constants.MerchantGroupEnum;
import com.retailcloud.platform.sdk.streaming.constants.TopicEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
@DependsOn("environmentUtils")
@Slf4j
public class EnvironmentTopicMapper {

    private EnvironmentTopicMapper() {

    }

    /**
     * Retrieves the list of subscription topics based on the environment and consumer.
     * @param consumer the consumer type
     * @return the list of subscription topics
     */
    public static List<String> getTopics(Consumer consumer) {
        List<Environment> environments = EnvironmentUtils.getEnvironmentEnums();
        List<String> topics = new ArrayList<>();
        for (Environment environment : environments) {
            switch (environment) {
                case BDA:
                    topics.addAll(getTopicList(consumer, MerchantGroupEnum.BDA));
                    break;
                case RR:
                    topics.addAll(getTopicList(consumer, MerchantGroupEnum.RR));
                    break;
                case ENTERPRISE:
                    topics.addAll(getTopicList(consumer, MerchantGroupEnum.ENTERPRISE));
                    break;
                case FELD:
                    topics.addAll(getTopicList(consumer, MerchantGroupEnum.FELD));
                    break;
                case HLSR:
                    topics.addAll(getTopicList(consumer, MerchantGroupEnum.HLSR));
                    break;
                case ANI:
                    topics.addAll(getTopicList(consumer, MerchantGroupEnum.ANI));
                    break;
                case PROD:
                    topics.addAll(getProdTopicList(consumer));
                    break;
                case GENERIC:
                case BETA:
                    topics.addAll(getTopicList(consumer, MerchantGroupEnum.GENERIC));
                    break;
                default:
                    log.error("Invalid environment value: {}", environment);
                    break;
            }
        }

        log.debug("Configured topics for environments {}: {}", environments, topics);
        return topics;
    }

    private static List<String> getTopicList(Consumer consumer, MerchantGroupEnum merchantGroup) {
        String topicKey = getTopicKey(consumer);
        return Collections.singletonList(topicKey + "." + merchantGroup.getKey());
    }

    private static List<String> getProdTopicList(Consumer consumer) {
        String topicKey = getTopicKey(consumer);
        return Stream.of(MerchantGroupEnum.values())
                .map(merchantGroup -> topicKey + "." + merchantGroup.getKey())
                .collect(Collectors.toList());
    }

    private static String getTopicKey(Consumer consumer) {
        switch (consumer) {
            case TRANSACTION:
                return TopicEnum.EVENT_TRANSACTION.getKey();
            case CATALOG:
                return TopicEnum.EVENT_CATALOG.getKey();
            case LOCATION:
                return TopicEnum.EVENT_LOCATION.getKey();
            case ENTERTAINMENT_EVENT:
                return TopicEnum.EVENT_ENTERTAINMENT.getKey();
            default:
                throw new IllegalArgumentException("Unknown consumer: " + consumer);
        }
    }
}
