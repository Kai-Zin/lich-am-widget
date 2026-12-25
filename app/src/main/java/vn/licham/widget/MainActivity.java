package vn.licham.widget;
import android.app.Activity; import android.os.Bundle; import android.widget.*;
public class MainActivity extends Activity {
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout box=new LinearLayout(this); box.setOrientation(1); box.setPadding(32,48,32,32);
 TextView title=new TextView(this); title.setTextSize(26); title.setText("Lịch Âm Việt"); box.addView(title);
 TextView desc=new TextView(this); desc.setTextSize(16); desc.setText("Chọn màu nền chung cho widget lịch và đồng hồ. OPPO: nền xám be trong suốt; chọn mức vừa để gần màu thư mục trên màn hình chính.\n\nThêm widget: nhấn giữ màn hình chính → Tiện ích → Lịch Âm Việt hoặc Đồng hồ Lịch Âm."); box.addView(desc);
 RadioGroup group=new RadioGroup(this); for(int i=0;i<ThemeColor.NAMES.length;i++){RadioButton b1=new RadioButton(this); b1.setId(100+i); b1.setText(ThemeColor.NAMES[i]); group.addView(b1); } group.check(100+ThemeColor.selected(this)); group.setOnCheckedChangeListener((g,id)->{if(id>=100 && id<108) ThemeColor.apply(this,id-100);}); box.addView(group); setContentView(box); }
}
