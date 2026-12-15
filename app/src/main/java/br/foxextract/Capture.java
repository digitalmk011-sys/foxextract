package br.foxextract;
import android.accessibilityservice.AccessibilityService;import android.view.accessibility.*;import android.content.*;import java.util.*;
public class Capture extends AccessibilityService {
 public static boolean active=false; public static String target=""; public static final LinkedHashSet<String> lines=new LinkedHashSet<>();
 public void onInterrupt(){active=false;}
 public void onAccessibilityEvent(AccessibilityEvent e){if(!active||e.getPackageName()==null||!target.equals(e.getPackageName().toString()))return; AccessibilityNodeInfo n=getRootInActiveWindow();if(n!=null){if(target.contentEquals(n.getPackageName()))walk(n);n.recycle();}}
 void walk(AccessibilityNodeInfo n){if(n.isPassword())return; CharSequence t=n.getText(); if(t==null)t=n.getContentDescription();if(t!=null&&n.isVisibleToUser()&&lines.size()<20000)lines.add(t.toString());for(int i=0;i<n.getChildCount();i++){AccessibilityNodeInfo c=n.getChild(i);if(c!=null){walk(c);c.recycle();}}}
}
