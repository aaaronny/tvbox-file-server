package it.aaaronny.tvboxserver;

import android.Manifest; import android.app.*; import android.content.*; import android.content.pm.PackageManager; import android.graphics.Color; import android.net.Uri; import android.os.*; import android.provider.Settings; import android.view.*; import android.widget.*;

public class MainActivity extends Activity {
    LinearLayout root; TextView status; Button toggle;
    int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
    TextView text(String s,int size){TextView t=new TextView(this);t.setText(s);t.setTextColor(Color.WHITE);t.setTextSize(size);t.setPadding(dp(18),dp(10),dp(18),dp(10));return t;}
    @Override public void onCreate(Bundle b){super.onCreate(b); if(Build.VERSION.SDK_INT>=23&&checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE)!=PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE,Manifest.permission.WRITE_EXTERNAL_STORAGE},7); build();}
    void build(){root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(28),dp(22),dp(28),dp(22));root.setBackgroundColor(Color.rgb(7,17,31));
        TextView title=text("TV Box Server",28); title.setTypeface(null,1); root.addView(title); root.addView(text("File server locale • Android TV",16));
        status=text("●  SERVER INATTIVO\n\nAvvia il server per accedere ai file dalla rete locale.",21); status.setTextColor(Color.LTGRAY); status.setBackgroundColor(Color.rgb(19,47,63)); root.addView(status,new LinearLayout.LayoutParams(-1,dp(150)));
        LinearLayout row=new LinearLayout(this); row.setPadding(0,dp(18),0,dp(8)); toggle=new Button(this); toggle.setText("AVVIA SERVER"); toggle.setOnClickListener(v->toggle()); row.addView(toggle,new LinearLayout.LayoutParams(0,dp(65),1)); Button web=new Button(this); web.setText("APRI PANNELLO WEB"); web.setOnClickListener(v->startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("http://127.0.0.1:8080")))); row.addView(web,new LinearLayout.LayoutParams(0,dp(65),1)); root.addView(row);
        TextView info=text("Il pannello web permette di esplorare la memoria interna e i volumi USB accessibili ad Android, con upload, download, creazione cartelle e log.",16); info.setTextColor(Color.GRAY); root.addView(info); setContentView(root); }
    void toggle(){ if(ServerService.running){stopService(new Intent(this,ServerService.class)); update(false);} else {startService(new Intent(this,ServerService.class)); update(true);} }
    void update(boolean on){toggle.setText(on?"ARRESTA SERVER":"AVVIA SERVER"); status.setText(on?"●  SERVER ATTIVO\n\nhttp://"+ServerService.ip(this)+":8080":"●  SERVER INATTIVO\n\nAvvia il server per accedere ai file dalla rete locale.");status.setTextColor(on?Color.rgb(100,255,140):Color.LTGRAY);}
    @Override protected void onResume(){super.onResume(); if(root!=null)update(ServerService.running);}
}
