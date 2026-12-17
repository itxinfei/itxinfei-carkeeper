package com.itxinfei.common.sms;


import com.aliyuncs.CommonRequest;
import com.aliyuncs.CommonResponse;
import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.profile.DefaultProfile;


public class SmsUtils {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(SmsUtils.class);

    public static final String VALIDATE_CODE = "SMS_206880236";//发送短信验证码
    public static final String ORDER_NOTICE = "SMS_206880498";//体检预约成功通知

    /**
     * 发送短信验证码
     * @param phoneNumbers
     * @param param
     */
    public static void validUserTelephone(String phoneNumbers,String param) {
        try {
            DefaultProfile profile = DefaultProfile.getProfile("cn-shanghai", "YOUR_ALIYUN_ACCESS_KEY_ID", "YOUR_ALIYUN_ACCESS_KEY_SECRET");
            IAcsClient client = new DefaultAcsClient(profile);

            CommonRequest request = new CommonRequest();
            request.setSysMethod(MethodType.POST);
            request.setSysDomain("dysmsapi.aliyuncs.com");
            request.setSysVersion("2017-05-25");
            request.setSysAction("SendSms");
            request.putQueryParameter("RegionId", "cn-shanghai");
            request.putQueryParameter("PhoneNumbers", phoneNumbers);
            request.putQueryParameter("SignName", "传智健康");
            request.putQueryParameter("TemplateCode", VALIDATE_CODE);
            request.putQueryParameter("TemplateParam", "{\"code\":\""+param+"\"}");

            CommonResponse response = client.getCommonResponse(request);
            log.info(response.getData());
        } catch (Exception e) {
            log.error("发送验证码失败", e);
            throw new RuntimeException("发送验证码失败");
        }
    }


    public static void orderSuccessMessage(String phoneNumbers,String param) {
        DefaultProfile profile = DefaultProfile.getProfile("cn-shanghai", "YOUR_ALIYUN_ACCESS_KEY_ID", "YOUR_ALIYUN_ACCESS_KEY_SECRET");
        IAcsClient client = new DefaultAcsClient(profile);

        CommonRequest request = new CommonRequest();
        request.setSysMethod(MethodType.POST);
        request.setSysDomain("dysmsapi.aliyuncs.com");
        request.setSysVersion("2017-05-25");
        request.setSysAction("SendSms");
        request.putQueryParameter("RegionId", "cn-shanghai");
        request.putQueryParameter("PhoneNumbers", phoneNumbers);
        request.putQueryParameter("SignName", "传智健康");
        request.putQueryParameter("TemplateCode", ORDER_NOTICE);
        request.putQueryParameter("TemplateParam", "{\"code\":\""+param+"\"}");
        try {
            CommonResponse response = client.getCommonResponse(request);
            log.info(response.getData());
        } catch (ClientException e) {
            log.error("发送预约成功短信失败", e);
        }
    }

    //1234
    public static void main(String[] args) throws ClientException {
        SmsUtils.orderSuccessMessage("YOUR_PHONE_NUMBER","9876");
    }
}