package com.kafka.str_consumer.listeners;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;


@Component
public class StrConsumerListener {

    private Logger log = LoggerFactory.getLogger(StrConsumerListener.class);

    @KafkaListener(groupId = "group-1",
            topicPartitions = @TopicPartition(topic="str-topic",partitions = {"0"})
            ,containerFactory="validMessageContainerFactory")
    public void listener(String message){

        log.info("LISTENER1 ::: Recibiendo un mensaje {}" , message);
    }

    @KafkaListener(groupId = "group-1",
            topicPartitions = @TopicPartition(topic="str-topic",partitions = {"1"})
            ,containerFactory="validMessageContainerFactory")
    public void listener2(String message){

        log.info("LISTENER2 ::: Recibiendo un mensaje {}" , message);
    }



    //cuando no indicamos una particion en el listener 3 escucha todas las particiones del str.topic
    @KafkaListener(groupId = "group-2", topics={"str-topic"}, containerFactory="validMessageContainerFactory")
    public void listener3(String message){

        log.info("LISTENER3 ::: Recibiendo un mensaje {}" , message);
    }



}
