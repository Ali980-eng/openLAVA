#include <unordered_set>
#include "cgen/micros.h"

#pragma once
#ifndef LAVA_DATA_HPP
#define LAVA_DATA_HPP
namespace lava {

    std::unordered_set<str> element_set;

    const std::unordered_set<str> java_key_words = {
        "if", 
        "for", 
        "while", 
        "switch", 
        "else", 
        "class", 
        "private", 
        "protected", 
        "public", 
        "static", 
        "void", 
        "byte", 
        "int", 
        "short", 
        "char", 
        "float", 
        "double"
    };

    const std::unordered_set<str> lava_key_words = {
        "pri", "pro", "dyn", "pub", 
        "lava.define", 
        "lava.std", 
        "lava.include"
    };

}
#endif // LAVA_DATA_HPP