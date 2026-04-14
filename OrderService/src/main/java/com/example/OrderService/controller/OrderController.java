package com.example.OrderService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

@RestController
@RequestMapping("/orders")
public class OrderController {

    /*Communicate with Plain JAVA*/
    @GetMapping("/{id}")
    public String getOrder(@PathVariable String id){
        HttpURLConnection httpURLConnection=null;
        try{
            String url="http://localhost:8082/product/"+id;
            URL obj=new URL(url);

            /*Creates an object of HttpUrlConnection. It is an envelope over TCP in which we specify all
            * details like URL, requestMethods and other properties */
            httpURLConnection=(HttpURLConnection) obj.openConnection();

            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("Accept","application/json");
            httpURLConnection.setConnectTimeout(100); /*Max time to establish a TCP connection*/
            httpURLConnection.setReadTimeout(500);  /*Max time to wait for server response*/


            /*HttpClient object is a wrapper around TCP connection,
            so before creating new HttpClient object,
            if first checks with "KeepAliveCache" class,
            if there is already an object present,
            if not it creates one object and also puts into the cache.
            key -> host:port
            value -> httpClient object*/
            BufferedReader in = new BufferedReader(new
                    InputStreamReader(httpURLConnection.getInputStream()));
            StringBuilder response=new StringBuilder();
            String responseLine=null;
            while((responseLine=in.readLine())!=null){
                response.append(responseLine);
            }
            in.close();
            System.out.println("Response in order controller: "+response.toString());
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        finally {
            if(httpURLConnection!=null){
                /*If response if fully read properly, then HttpClient is returned back to KeepAlive cache
                * else the connection gets closed */
                httpURLConnection.disconnect();
            }
        }
        return "Get order with id: "+id;
    }
}
