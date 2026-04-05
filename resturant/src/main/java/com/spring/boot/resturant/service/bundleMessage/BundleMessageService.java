package com.spring.boot.resturant.service.bundleMessage;

import com.spring.boot.resturant.helper.BundleMessage;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.stereotype.Component;

import java.util.Locale;
@Component
public class BundleMessageService {

    private static ResourceBundleMessageSource messageSource;

    public  BundleMessageService(ResourceBundleMessageSource messageSource)
    {
        this.messageSource = messageSource;
    }
    public static String getBundleMessageAr(String key) {
        return messageSource.getMessage(key,null,new Locale("ar"));
    }


    public static String getBundleMessageEn(String key) {
        return messageSource.getMessage(key,null,new Locale("en"));
    }

    public static BundleMessage getBundleMessageWithArandEn(String key)
    {
        try{
            return  new BundleMessage(
                    messageSource.getMessage(key,null,new Locale("ar"))
                    ,
                    messageSource.getMessage(key,null, new Locale("en"))

            );
        }catch (Exception e){
            return new BundleMessage(key);
        }
    }
}
