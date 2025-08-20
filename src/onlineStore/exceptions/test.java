package onlineStore.exceptions;

import dWD.onlineStore.Product;
import dWD.onlineStore.Store;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.*;
import java.util.stream.Collectors;

public class test {




   public static void main(String[] args) throws NoSuchFieldException {
      Class obj1 = Store.class;
      Method[] method = obj1.getMethods();
      Field[] fields = obj1.getFields();
      Arrays.stream(method).forEach(a-> System.out.println(a.getName() + a.getReturnType()));
      Arrays.stream(fields).forEach(a-> System.out.println(a.getName() + a.getType()));
   }
   public static Optional<Boolean> greetUser(Optional<String> name) {
         return Optional.of(name.map(x -> (Boolean) !x.isEmpty()).orElse(Boolean.valueOf(false)));
   }
   public static Optional<String> concatOptionals(Optional<String> first, Optional<String> second) {
      Optional<String> af = Optional.empty();
      if (!first.isEmpty() && !second.isEmpty()) {
      af.map( a ->first.get() + "" + second.get());


      }
   return af;
   }
   public static Optional<Integer> square(Optional<Integer> number){
      return number.map(a-> (Integer) (a*a));
   }
   public static Optional<Product> getProductByName(Map<String, List<Product>> database, String productName){
      Store store = new Store("a");
   return null;
   }
   public static Optional<Integer> parseInteger(String input){
      return Optional.of(Integer.parseInt(input));
   }
   public static List<String> replaceNulls(List<Optional<String>> list) {
      List<String> result = new ArrayList<>();
      return  list.stream().map(opt -> opt.orElse("—")).collect(Collectors.toList());
   }
}

