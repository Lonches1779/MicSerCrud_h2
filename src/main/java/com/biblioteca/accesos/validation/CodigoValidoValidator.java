package com.biblioteca.accesos.validation;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
public class CodigoValidoValidator implements ConstraintValidator<CodigoValido,String>{
 private static final String ALFANUM_8="^[A-Za-z0-9]{8}$";
 public boolean isValid(String v,ConstraintValidatorContext c){
  if(v==null)return false;
  if(!v.matches(ALFANUM_8))return false;
  boolean tieneDigito=v.chars().anyMatch(Character::isDigit);
  return tieneDigito;
 }
}