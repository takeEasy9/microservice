package com.microservice.mcp.stdio.server;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description
 * @createDate 2026/5/9 21:25
 * @since 1.0.0
 */
@Service
public class DateTimeService {
    @Tool(description = "获取用户所在时区的当前时间")
    String getCurrentDateTime() {
        return LocalDateTime.now().atZone(LocaleContextHolder.getTimeZone().toZoneId()).toString();
    }

    @Tool(description = "为用户设置一个闹铃，返回的时间格式为ISO-DATE-TIME")
    String setAlarm(String time) {
        LocalDateTime alarmTime = LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME);
        return alarmTime + "的闹铃已经设置完成";
    }
}
