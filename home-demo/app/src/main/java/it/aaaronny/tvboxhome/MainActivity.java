package it.aaaronny.tvboxhome;
import android.app.*;import android.os.*;import android.content.*;import android.net.Uri;import android.view.*;import android.webkit.*;import android.widget.*;
public class MainActivity extends Activity{
 WebView web; Button home;
 int dp(int n){return(int)(n*getResources().getDisplayMetrics().density+.5f);}
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setFlags(1024,1024);FrameLayout f=new FrameLayout(this);web=new WebView(this);web.setFocusable(true);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.setWebViewClient(new WebViewClient());web.loadUrl("https://www.google.com");f.addView(web,new FrameLayout.LayoutParams(-1,-1));home=new Button(this);home.setText("HOME TIM");home.setTextSize(16);home.setFocusable(true);home.setOnClickListener(v->openHome());FrameLayout.LayoutParams p=new FrameLayout.LayoutParams(dp(190),dp(68),Gravity.BOTTOM|Gravity.END);p.setMargins(0,0,dp(28),dp(24));f.addView(home,p);setContentView(f);home.requestFocus();}
 void openHome(){try{Intent i=new Intent(Intent.ACTION_MAIN);i.addCategory(Intent.CATEGORY_HOME);i.setComponent(new ComponentName("timvision.launcher","com.canal.box.ui.boot.BoxMainActivity"));i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);startActivity(i);}catch(Exception e){startActivity(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME));}}
 public boolean dispatchKeyEvent(KeyEvent e){if(e.getAction()==0&&e.getKeyCode()==KeyEvent.KEYCODE_MENU){openHome();return true;}return super.dispatchKeyEvent(e);}
}
