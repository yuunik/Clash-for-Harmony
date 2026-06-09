package main

/*
#include <stdlib.h>

// Typedef for the C callback we will receive from C++
typedef void (*TrafficCallback)(const char* eventJson);

// Global variable to hold the callback pointer
static TrafficCallback g_callback = NULL;

// Helper to set the callback
static void setCallback(TrafficCallback cb) {
    g_callback = cb;
}

// Helper to call the callback from Go
static void invokeCallback(const char* json) {
    if (g_callback != NULL) {
        g_callback(json);
    }
}
*/
import "C"

import (
	"fmt"
	"os"
	"time"
	"unsafe"
)

var isRunning bool = false

//export registerTrafficCallback
func registerTrafficCallback(cb C.TrafficCallback) {
	C.setCallback(cb)
}

//export startVpnNative
func startVpnNative(fd C.int) {
	fmt.Printf("Golang Core: Starting VPN on fd %d\n", fd)
	isRunning = true

	f := os.NewFile(uintptr(fd), "tun")
	if f == nil {
		fmt.Println("Golang Core: Failed to create file from fd")
		return
	}

	// Simulate background loop publishing traffic events
	go func() {
		up := 1024
		down := 2048
		for isRunning {
			time.Sleep(1 * time.Second)
			up += 256
			down += 512
			
			// Build JSON payload
			jsonStr := fmt.Sprintf(`{"type":"traffic","up":%d,"down":%d}`, up, down)
			cStr := C.CString(jsonStr)
			
			// Invoke C callback
			C.invokeCallback(cStr)
			
			C.free(unsafe.Pointer(cStr))
		}
	}()
}

//export stopVpnNative
func stopVpnNative() {
	fmt.Println("Golang Core: Stopping VPN")
	isRunning = false
}

func main() {
}
