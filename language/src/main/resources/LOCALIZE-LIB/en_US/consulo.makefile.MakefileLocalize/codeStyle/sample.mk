# Simple Makefile
include make.mk

all: hello

GCC = gcc \
           -O2

.o.c:
ifeq ($(FOO),'bar')
	$(GCC) -c qwe \
              -Wall
else
	echo "Hello World"
endif
