package com.cg.pixelguardian;
import org.junit.Test;
import static org.junit.Assert.*;
public class RecoveryAdvisorTest {
 @Test public void allChecksPass() {
  String s=RecoveryAdvisor.advice(true,true,true,true);
  assertTrue(s.contains("PASS"));
  assertFalse(s.contains("REVIEW"));
 }
 @Test public void missingChecksGiveSpecificActions() {
  String s=RecoveryAdvisor.advice(false,false,false,false);
  assertTrue(s.contains("six hours"));
  assertTrue(s.contains("FutureTrace"));
  assertTrue(s.contains("notification settings"));
  assertTrue(s.contains("10 MiB"));
 }
 @Test public void recoveryNeverClaimsAutomaticRepair() {
  String s=RecoveryAdvisor.advice(false,true,true,true);
  assertTrue(s.contains("No automatic permission changes"));
  assertFalse(s.contains("PASS"));
 }
}