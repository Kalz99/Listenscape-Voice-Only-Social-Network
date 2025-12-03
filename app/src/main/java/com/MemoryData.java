package com;


import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.ObjectOutputStream;
import android.content.Context;

public class MemoryData {

    public static void SaveData(String data, Context context){
        try{
            FileOutputStream fileOutputStream= context.openFileOutput("data.txt", Context.MODE_PRIVATE);
            fileOutputStream.write(data.getBytes());
            fileOutputStream.close();
        }catch (Exception e){

        }
    }

    public static void SaveLastMsg(String data,String chatid, Context context){
        try{
            FileOutputStream fileOutputStream= context.openFileOutput(chatid+".txt", Context.MODE_PRIVATE);
            fileOutputStream.write(data.getBytes());
            fileOutputStream.close();
        }catch (Exception e){

        }
    }

    public static String getData(Context context){
        String data="";
        try{
            FileInputStream fis=context.openFileInput("data.txt");
            InputStreamReader isr= new InputStreamReader(fis);
            BufferedReader bufferedReader=new BufferedReader(isr);
            StringBuilder sb=new StringBuilder();
            String line;
            while((line = bufferedReader.readLine()) !=null){
                sb.append(line);
            }
            data=sb.toString();
        }catch(Exception e){

        }
        return data;

    }
    public static String getLastMsg(Context context,String chatid){
        String data="0";
        try{
            FileInputStream fis=context.openFileInput(chatid+".txt");
            InputStreamReader isr= new InputStreamReader(fis);
            BufferedReader bufferedReader=new BufferedReader(isr);
            StringBuilder sb=new StringBuilder();
            String line;
            while((line = bufferedReader.readLine()) !=null){
                sb.append(line);
            }
            data=sb.toString();
        }catch(Exception e){

        }
        return data;

    }
}
