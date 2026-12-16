package com.streamshield.app;
import android.app.*;import android.os.*;import android.content.*;import android.net.VpnService;import android.view.*;import android.widget.*;
public class MainActivity extends Activity {
 CheckBox netflix,hulu,peacock,monitor; EditText rules; TextView status,log; Handler handler=new Handler(Looper.getMainLooper());
 final Runnable refresh=new Runnable(){public void run(){status.setText(DnsVpn.status);log.setText(DnsVpn.logs());handler.postDelayed(this,1000);}};
 @Override public void onCreate(Bundle b){super.onCreate(b); ScrollView scroll=new ScrollView(this); LinearLayout layout=new LinearLayout(this);layout.setOrientation(1);layout.setPadding(40,32,40,32);scroll.addView(layout);setContentView(scroll);
 TextView title=new TextView(this);title.setText("StreamShield · 0.2");title.setTextSize(30);layout.addView(title);status=new TextView(this);layout.addView(status);
 TextView info=new TextView(this);info.setText("Experimental streaming DNS filter. Select services and restart the VPN after changing selections. One domain per line; subdomains also match. DNS uses Cloudflare (1.1.1.1).");layout.addView(info);
 netflix=check(layout,"Netflix","netflix",true);hulu=check(layout,"Hulu","hulu",true);peacock=check(layout,"Peacock","peacock",true);monitor=check(layout,"Monitoring only (no blocking)","monitor",true);
 rules=new EditText(this);rules.setHint("example.com");rules.setMinLines(3);rules.setInputType(android.text.InputType.TYPE_CLASS_TEXT|android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE|android.text.InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);rules.setText(getSharedPreferences("settings",0).getString("rules",""));layout.addView(rules);
 button(layout,"Save rules",()->save());button(layout,"Start streaming filter",()->{save();Intent i=VpnService.prepare(this);if(i!=null)startActivityForResult(i,10);else start();});button(layout,"Stop filter",()->stopService(new Intent(this,DnsVpn.class)));button(layout,"Clear traffic log",()->{DnsVpn.clear();log.setText("");});log=new TextView(this);log.setTextIsSelectable(true);layout.addView(log);}
 CheckBox check(LinearLayout l,String label,String key,boolean def){CheckBox c=new CheckBox(this);c.setText(label);c.setChecked(getSharedPreferences("settings",0).getBoolean(key,def));l.addView(c);return c;}
 void button(LinearLayout l,String t,Runnable r){Button b=new Button(this);b.setText(t);b.setOnClickListener(v->r.run());l.addView(b);}
 void save(){getSharedPreferences("settings",0).edit().putString("rules",rules.getText().toString()).putBoolean("netflix",netflix.isChecked()).putBoolean("hulu",hulu.isChecked()).putBoolean("peacock",peacock.isChecked()).putBoolean("monitor",monitor.isChecked()).apply();}
 void start(){startForegroundService(new Intent(this,DnsVpn.class));}
 @Override protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d);if(r==10&&c==RESULT_OK)start();}
 @Override protected void onResume(){super.onResume();handler.post(refresh);}@Override protected void onPause(){handler.removeCallbacks(refresh);super.onPause();}
}