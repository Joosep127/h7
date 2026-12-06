import java.util.*;

/**
 * Prefix codes and Huffman tree.
 * Tree depends on source data.
 */
public class Huffman {

   private class midPoint {
      public midPoint left = null;
      public midPoint right = null;
      public int sum;
      public String string;

      midPoint (int sum, String string) {
         this.sum = sum;
         this.string = string;
      }

      public void addPoints(midPoint left, midPoint right) {
         this.left = left;
         this.right = right;
      }
   }

   private class Tree {
      public midPoint firstNode = null;
      public int length = -1;

      public String genWord(byte[] bytes) {
         if (firstNode == null) {
            return "";
         }
         int counter = 0;
         StringBuilder a = new StringBuilder();
         midPoint currentNode = this.firstNode;
         for (byte b : bytes) {
            int unsignedByte = b & 0xFF;
            for (int i = 7; i >= 0; i--) {
               if (counter++ >= length) return a.toString();
               int bit = (unsignedByte >> i) & 1;
               if (bit == 0) {
                  currentNode = currentNode.left;
               } else if (bit == 1) {
                  currentNode = currentNode.right;
               }
               if (currentNode.string.length() == 1) {
                  a.append(currentNode.string);
                  currentNode = this.firstNode;
               }
            }
         }
         return a.toString();
      }

      public byte[] genByte(byte[] bytes) {
         if (firstNode == null) {
            return "";
         }
         int counter = 0;
         StringBuilder a = new StringBuilder();
         midPoint currentNode = this.firstNode;
         for (byte b : bytes) {
            int unsignedByte = b & 0xFF;
            for (int i = 7; i >= 0; i--) {
               if (counter++ >= length) return a.toString();
               int bit = (unsignedByte >> i) & 1;
               if (bit == 0) {
                  currentNode = currentNode.left;
               } else if (bit == 1) {
                  currentNode = currentNode.right;
               }
               if (currentNode.string.length() == 1) {
                  a.append(currentNode.string);
                  currentNode = this.firstNode;
               }
            }
         }
         return a.toString();
      }

      public void genNodes(List<midPoint> midPoints) {
         length = midPoints.size();
         if (midPoints.isEmpty()) {
            return;
         }
         while (midPoints.size() > 1) {
            midPoint low = null;
            midPoint high = null;
            for (midPoint p : midPoints) {
               if (low == null || p.sum < low.sum) {
                  high = low;
                  low = p;
               } else if (high == null || p.sum < high.sum) {
                  high = p;
               }
            }
            midPoint n = new midPoint(high.sum + low.sum, high.string + low.string);
            n.addPoints(high, low);
            midPoints.remove(high);
            midPoints.remove(low);
            midPoints.add(n);
         }
         firstNode = midPoints.getFirst();
      }
   }

   // TODO!!! Your instance variables here!
   private byte[] orig;
   private Tree t;

   /** Constructor to build the Huffman code for a given bytearray.
    * @param original source data
    */
   Huffman (byte[] original) {
      orig = original;
   }

   /** Length of encoded data in bits. 
    * @return number of bits
    */
   public int bitLength() {
      return this.t.length;
   }

   private void freqGen(byte[] origData) {
      Map<Character, Integer> f = new HashMap<Character, Integer>();

      for (byte c : origData) {
         Character ch = (char) c;
         f.put(ch, f.getOrDefault(ch, 0) + 1);
      }

      List<midPoint> points = new ArrayList<midPoint>();

      for (Character k : f.keySet()) {
         points.add(new midPoint(f.get(k) ,k.toString()));
      }
      this.t = new Tree();
      t.genNodes(points);

   }


   /** Encoding the byte array using this prefixcode.
    * @param origData original data
    * @return encoded data
    */
   public byte[] encode (byte [] origData) {
      freqGen(origData);
      return t.genByte();
   }

   /** Decoding the byte array using this prefixcode.
    * @param encodedData encoded data
    * @return decoded data (hopefully identical to original)
    */
   public byte[] decode (byte[] encodedData) {
      return t.genWord(encodedData).getBytes();
   }

   /** Main method. */
   public static void main (String[] params) {
      String tekst = "AAAAAAAAAAAAABBBBBBCCCDDEEF";
      byte[] orig = tekst.getBytes();
      Huffman huf = new Huffman (orig);
      byte[] kood = huf.encode (orig);
      byte[] orig2 = huf.decode (kood);
      // must be equal: orig, orig2
      System.out.println (Arrays.equals (orig, orig2));
      int lngth = huf.bitLength();
      System.out.println ("Length of encoded data in bits: " + lngth);
      // TODO!!! Your tests here!
   }
}

