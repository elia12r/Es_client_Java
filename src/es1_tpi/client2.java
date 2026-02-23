/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es1_tpi;
import java.io.*;
import java.net.*;

/**
 *
 * @author Administrator
 */
public class client2 {
    
  String nomeServer = "nomeServer";      //indirizzo del server
  int portaServer   = 6789;              //porta per servizio
  DataInputStream in;                    //stream di input 
  DataOutputStream out;
  protected Socket connetti() throws IOException
  {
      Socket socket = new Socket (nomeServer, portaServer);
      
      out = new DataOutputStream (socket.getOutputStream ());
      in = new DataInputStream (socket.getInputStream ());
      
      return socket;
  }
//stream di output
  

}
