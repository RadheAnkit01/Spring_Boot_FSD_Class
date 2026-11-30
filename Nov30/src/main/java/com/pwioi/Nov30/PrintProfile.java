package com.pwioi.Nov30;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
//we can set one or multiple profile so run only when that profile is active
@Profile({"prod","dev"})
public class PrintProfile {
    @Value("${greetings}")
    private String greetings;
    @Value("${myspring.datasource}")
    private String dataSource;
    @Value("${myspring.username}")
    private String userName;
    @Value("${myspring.password}")
    private String password;

    @Override
    public String toString() {
        return "PrintProfile{" +
                "greetings='" + greetings + '\'' +
                ", dataSource='" + dataSource + '\'' +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                '}';
    }

    public String getGreetings() {
        return greetings;
    }

    public void setGreetings(String greetings) {
        this.greetings = greetings;
    }

    public String getDataSource() {
        return dataSource;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
