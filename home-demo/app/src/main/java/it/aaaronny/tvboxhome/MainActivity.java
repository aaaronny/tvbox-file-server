package it.aaaronny.tvboxhome;

import android.app.*;import android.os.*;import android.content.*;import android.webkit.*;import android.net.*;import java.io.*;import java.net.*;import java.util.*;

public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setFlags(1024,1024);web=new WebView(this);web.setFocusable(true);web.setFocusableInTouchMode(true);WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);web.setWebViewClient(new WebViewClient());web.addJavascriptInterface(new Bridge(),"Android");web.loadUrl("file:///android_asset/home/index.html");setContentView(web);web.requestFocus();}
 public class Bridge {
  @JavascriptInterface public String deviceModel(){return Build.MODEL;}
  @JavascriptInterface public String androidVersion(){return Build.VERSION.RELEASE;}
  @JavascriptInterface public String memory(){ActivityManager.MemoryInfo i=new ActivityManager.MemoryInfo();((ActivityManager)getSystemService(ACTIVITY_SERVICE)).getMemoryInfo(i);return fmt(i.availMem)+" disponibili / "+fmt(i.totalMem);}
  @JavascriptInterface public String storage(){StatFs s=new StatFs(Environment.getDataDirectory().getPath());long t=s.getBlockCountLong()*s.getBlockSizeLong(),f=s.getAvailableBlocksLong()*s.getBlockSizeLong();return fmt(f)+" liberi / "+fmt(t);}
  @JavascriptInterface public String cpu(){try{long[]a=cpuRead();Thread.sleep(180);long[]b=cpuRead();long idle=b[0]-a[0],total=b[1]-a[1];return total<1?"n/d":String.format(Locale.US,"%.0f%% utilizzata",100.0*(total-idle)/total);}catch(Exception e){return "n/d";}}
  @JavascriptInterface public String network(){try{Enumeration<NetworkInterface> n=NetworkInterface.getNetworkInterfaces();while(n.hasMoreElements()){Enumeration<InetAddress>a=n.nextElement().getInetAddresses();while(a.hasMoreElements()){InetAddress x=a.nextElement();if(!x.isLoopbackAddress()&&x instanceof Inet4Address)return x.getHostAddress();}}}catch(Exception e){}return "non disponibile";}
  @JavascriptInterface public String connection(){ConnectivityManager c=(ConnectivityManager)getSystemService(CONNECTIVITY_SERVICE);NetworkInfo i=c==null?null:c.getActiveNetworkInfo();return i!=null&&i.isConnected()?"connessa":"non connessa";}
  @JavascriptInterface public void openOriginalHome(){try{Intent i=new Intent(Intent.ACTION_MAIN);i.addCategory(Intent.CATEGORY_HOME);i.setComponent(new ComponentName("timvision.launcher","com.canal.box.ui.boot.BoxMainActivity"));i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);startActivity(i);}catch(Exception e){startActivity(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME));}}
  private String fmt(long b){return b<1048576?(b/1024)+" KB":String.format(Locale.US,"%.1f GB",b/1073741824.0);}
  private long[]cpuRead()throws Exception{BufferedReader r=new BufferedReader(new FileReader("/proc/stat"));String[]p=r.readLine().trim().split("\\s+");r.close();long u=Long.parseLong(p[1]),n=Long.parseLong(p[2]),s=Long.parseLong(p[3]),i=Long.parseLong(p[4]);return new long[]{i,u+n+s+i};}
 }
}
