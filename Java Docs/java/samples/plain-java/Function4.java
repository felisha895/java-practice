// Java file with 4 functions, 10 parameters each

public class Function4 {
    static String bugChecks(String val1, String val2, String val3, String val4, String val5, String val6, String val7, String val8, String val9, String val10) {
        String output = "Bug checks: " + val1 + ", " + val2 + ", " + val3 + ", " + val4 + ", " + val5 + ", " + val6 + ", " + val7 + ", " + val8 + ", " + val9 + ", " + val10;
        return output;
    }
    static String bugCheckNames(String name1, String name2, String name3, String name4, String name5, String name6, String name7, String name8, String name9, String name10) {
        String output = "Bug check names: " + name1 + ", " + name2 + ", " + name3 + ", " + name4 + ", " + name5 + ", " + name6 + ", " + name7 + ", " + name8 + ", " + name9 + ", " + name10;
        return output;
    }
    static String bugCheckDescs(String desc1, String desc2, String desc3, String desc4, String desc5, String desc6, String desc7, String desc8, String desc9, String desc10) {
        String write1 = desc1 + " happens when a driver tries to access a pageable memory at a process IRQL (interrupt request level) that is too high. ";
        String write2 = desc2 + " occurs when the system cannot find data that should be in the nonpaged area of memory. ";
        String write3 = desc3 + " happens when a kernel-mode program generates an exception that the error handler did not catch. ";
        String write4 = desc4 + " occurs when there is an exception while executing a system service routine. ";
        String write5 = desc5 + " happens when a kernel-mode driver or a Windows service tries to access a memory location without proper access rights. ";
        String write6 = desc6 + " indicates that the pool header is corrupt. ";
        String write7 = desc7 + " indicates a severe memory management error. ";
        String write8 = desc8 + " indicates that the BIOS in your computer is not fully ACPI compliant. ";
        String write9 = desc9 + " indicates that the processor is not processing interrupts within the allocated time interval. ";
        String write10 = desc10 + " indicates that an attempt to reset the display driver and recover from a timeout failed. ";
        String output = "Bug check descriptions: " + write1 + write2 + write3 + write4 + write5 + write6 + write7 + write8 + write9 + write10;
        return output;
    }
    static String bugCheckSolutions(String sol1, String sol2, String sol3, String sol4, String sol5, String sol6, String sol7, String sol8, String sol9, String sol10) {
        String solution1 = "If experiencing " + sol1 + ", update or roll back device drivers. Another solution is to run a memory diagnostic tool. Solution 3 is to remove any software or hardware recently added. Solution 4 is to perform a clean boot. Solution 5 is to perform System Restore. A last resort is replacing the RAM. ";
        String solution2 = "If experiencing " + sol2 + ", check for faulty RAM using a memory diagnostic tool. Another solution is to update or roll back device drivers. A third solution is to disable or remove any newly installed hardware or software. ";
        String solution3 = "If experiencing " + sol3 + ", access Safe Mode to stop any services or drivers that may be causing the issue.";
        String solution4 = "If experiencing " + sol4 + ", ";
        String solution5 = "If experiencing " + sol5 + ", ";
        String solution6 = "If experiencing " + sol6 + ", try removing the corrupt driver or software or perform a System Restore to a previous point when the software or driver wasn't installed. ";
        String solution7 = "If experiencing " + sol7 + ", ";
        String solution8 = "If experiencing " + sol8 + ", ";
        String solution9 = "If experiencing " + sol9 + ", ";
        String solution10 = "If experiencing " + sol10 + ", ";
        String output = "Bug check solutions: " + solution1 + solution2 + solution3 + solution4 + solution5 + solution6 + solution7 + solution8 + solution9 + solution10;
        return output;
    }
    public static void main(String[] args) {
        System.out.println(bugChecks("0x0000000A", "0x0000001E", "0x00000024", "0x0000003B", "0x0000004E", "0x00000050", "0x0000007A", "0x000000A5", "0x00000101", "0x00000116"));
        System.out.println(bugCheckNames("DRIVER_IRQL_NOT_LESS_OR_EQUAL", "PAGE_FAULT_IN_NONPAGED_AREA", "KMODE_EXCEPTION_NOT_HANDLED", "SYSTEM_SERVICE_EXCEPTION", "IRQL_NOT_LESS_OR_EQUAL", "BAD_POOL_HEADER", "MEMORY_MANAGEMENT", "ACPI_BIOS_ERROR", "CLOCK_WATCHDOG_TIMEOUT", "VIDEO_TDR_FAILURE"));
        System.out.println(bugCheckDescs("DRIVER_IRQL_NOT_LESS_OR_EQUAL", "PAGE_FAULT_IN_NONPAGED_AREA", "KMODE_EXCEPTION_NOT_HANDLED", "SYSTEM_SERVICE_EXCEPTION", "IRQL_NOT_LESS_OR_EQUAL", "BAD_POOL_HEADER", "MEMORY_MANAGEMENT", "ACPI_BIOS_ERROR", "CLOCK_WATCHDOG_TIMEOUT", "VIDEO_TDR_FAILURE"));
        System.out.println(bugCheckSolutions("DRIVER_IRQL_NOT_LESS_OR_EQUAL", "PAGE_FAULT_IN_NONPAGED_AREA", "KMODE_EXCEPTION_NOT_HANDLED", "SYSTEM_SERVICE_EXCEPTION", "IRQL_NOT_LESS_OR_EQUAL", "BAD_POOL_HEADER", "MEMORY_MANAGEMENT", "ACPI_BIOS_ERROR", "CLOCK_WATCHDOG_TIMEOUT", "VIDEO_TDR_FAILURE"));
    }
}
