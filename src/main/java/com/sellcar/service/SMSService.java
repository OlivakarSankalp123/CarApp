package com.sellcar.service;

import com.sellcar.config.TwilioConfig;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.apache.commons.codec.language.bm.Rule;
import org.springframework.stereotype.Service;

@Service
public class SMSService {

    private final TwilioConfig twilioConfig;

    public SMSService(TwilioConfig twilioConfig) {
        this.twilioConfig = twilioConfig;
    }

    public void sendSMS(String to,String body){
        Message.creator(
                new PhoneNumber(to),
                new PhoneNumber(twilioConfig.getTwilioPhoneNumber()),
                body
        ).create();
    }
}
