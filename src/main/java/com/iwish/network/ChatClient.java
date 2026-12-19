/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.iwish.network;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

/**
 *
 * @author Lenovo
 */
public class ChatClient {
    Socket mySocket;
    DataInputStream dis ;
    DataOutputStream dos;
    String username;//unique
    public ChatClient(String username){
        this.username=username;
        try{
        mySocket = new Socket("127.0.0.1", 5005);
        dis = new DataInputStream(mySocket.getInputStream ());
        dos = new DataOutputStream(mySocket.getOutputStream ());
        //dos.writeUTF("Test Test");
        dos.writeUTF(username);
        dos.flush();
        String replyMsg = dis.readUTF();
        System.out.println(replyMsg);
        }
        catch(IOException ex){
            ex.printStackTrace();
        }
        finally {
    try {
        if (mySocket != null) {
            mySocket.close();
        }
    } catch (IOException ex) {
        ex.printStackTrace();
    }
}


    }
    public static void main(String[] args){
         new ChatClient("ahmed");
    }

}
