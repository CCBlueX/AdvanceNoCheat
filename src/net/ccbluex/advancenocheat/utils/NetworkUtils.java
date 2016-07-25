/**
 * 
 */
package net.ccbluex.advancenocheat.utils;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;

/**
 * @author Izuna Seikatsu
 *
 */
public class NetworkUtils {

	public static void downloadFile(String url_str, String OutputPath) throws IllegalStateException, MalformedURLException, ProtocolException, IOException {
		FileOutputStream os = new FileOutputStream(OutputPath);
		URL url = new URL(url_str.replace(" ", "%20"));
		HttpURLConnection conn = (HttpURLConnection) url.openConnection();
		conn.setRequestMethod("GET");
		conn.connect();
		int responseCode = conn.getResponseCode();
		if(responseCode == HttpURLConnection.HTTP_OK){
			byte tmp_buffer[] = new byte[4096];
			InputStream is = conn.getInputStream();
			int n;
			while((n = is.read(tmp_buffer)) > 0){
				os.write(tmp_buffer, 0, n);
				os.flush();
			}
			os.close();
		}else{
			os.close();
			throw new IllegalStateException("HTTP response: " + responseCode);
		}
	}

	public static String readURL(String url) {
		try{
			URL URL = new URL(url);
			Reader is = new InputStreamReader(URL.openStream());
			BufferedReader in = new BufferedReader(is);
			String read = "";
			for(String s; (s = in.readLine()) != null;){
				if(read != ""){
					read = read + "\n" + s;
				}else{
					read = s;
				}
			}
			in.close();
			is.close();
			return read;
		}catch(IOException e){
			e.printStackTrace();
			return null;
		}
	}
	
	public static boolean isOnline() throws Exception {
		 URL url = new URL("http://www.google.de/");
		 if(url.openStream() != null)
			 return true;
		return false;
	}
}