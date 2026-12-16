package com.streamshield.app;
import java.util.*;import java.nio.charset.StandardCharsets;
final class DnsPacket {
 static int get(byte[] a,int i){return ((a[i]&255)<<8)|(a[i+1]&255);}static void put(byte[] a,int i,int v){a[i]=(byte)(v>>>8);a[i+1]=(byte)v;}
 static int end(byte[] q){if(q.length<17||get(q,4)!=1||(q[2]&128)!=0)return -1;int i=12;while(i<q.length){int l=q[i++]&255;if(l==0)return i+4<=q.length?i+4:-1;if(l>63||i+l>q.length||i+l>255+12)return -1;i+=l;}return -1;}
 static String name(byte[] q){if(end(q)<0)return null;StringJoiner s=new StringJoiner(".");int i=12;while(q[i]!=0){int l=q[i++]&255;s.add(new String(q,i,l,StandardCharsets.US_ASCII));i+=l;}return s.toString().toLowerCase(Locale.ROOT);}
 static byte[] error(byte[] q,int code){byte[] a=Arrays.copyOf(q,end(q));a[2]=(byte)(0x80|(q[2]&0x79));a[3]=(byte)(0x80|code);for(int i=6;i<12;i++)a[i]=0;return a;}
 static byte[] wrap(byte[] p,int h,byte[] a){byte[] r=new byte[28+a.length];r[0]=0x45;put(r,2,r.length);r[8]=64;r[9]=17;System.arraycopy(p,16,r,12,4);System.arraycopy(p,12,r,16,4);put(r,10,checksum(r));put(r,20,53);put(r,22,get(p,h));put(r,24,a.length+8);System.arraycopy(a,0,r,28,a.length);return r;}
 static int checksum(byte[] r){int sum=0;for(int i=0;i<20;i+=2)sum+=get(r,i);while((sum>>>16)!=0)sum=(sum&65535)+(sum>>>16);return (~sum)&65535;}
}