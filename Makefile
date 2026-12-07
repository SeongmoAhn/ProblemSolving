CC = g++
TARGET = prog
# PLATFORM: boj | mincoding | programmers | jungol
# PLATFORM = boj
# PLATFORM = mincoding
PLATFORM = programmers
# PLATFORM = jungol
NUMBER = 42839.cpp
OPTION = -std=c++17 -o
EXT = $(suffix $(NUMBER))
LANG_DIR = $(patsubst .%,%,$(EXT))
# boj만 언어별 폴더(boj/cpp, boj/java)를 사용
ifeq ($(PLATFORM),boj)
SRC = $(PLATFORM)/$(LANG_DIR)/$(NUMBER)
else
SRC = $(PLATFORM)/$(NUMBER)
endif
FORM = form/form.$(PLATFORM)$(EXT)

ifeq ($(EXT),.java)
BUILD = javac -d out $(SRC)
RUN = java -cp out Main
else
BUILD = $(CC) $(OPTION) $(TARGET) $(SRC)
RUN = ./$(TARGET)
endif

$(TARGET) : $(SRC)
	$(BUILD)
	$(RUN)

run : $(TARGET)
	$(RUN)

cp :
	mkdir -p $(dir $(SRC))
	cp $(FORM) $(SRC)
	code $(SRC)

git :
	git add $(SRC)
	git commit -m "$(PLATFORM) $(NUMBER)"
	git push

clean : 
	rm -f $(TARGET)
	rm -rf out
