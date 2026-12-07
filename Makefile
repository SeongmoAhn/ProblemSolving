CC = g++
TARGET = prog
# PLATFORM: boj | mincoding | programmers | jungol
PLATFORM = boj
# PLATFORM = mincoding
# PLATFORM = programmers
# PLATFORM = jungol
NUMBER = 2557.java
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

# input.txt가 있으면 입력으로 사용하고, 없으면 키보드로 입력
INPUT = $(if $(wildcard input.txt),< input.txt)

ifeq ($(EXT),.java)
BUILD = javac -d out $(SRC)
RUN = java -cp out Main $(INPUT)
else
BUILD = $(CC) $(OPTION) $(TARGET) $(SRC)
RUN = ./$(TARGET) $(INPUT)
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
