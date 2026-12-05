#include <unordered_set>
#include "cformat/structure.h"
#include "cformat/types.h"

#pragma once
#ifndef OPENLDK_LAVA_DATA_HPP
#define OPENLDK_LAVA_DATA_HPP

namespace lava {

    std::unordered_set<ocf::str> element_set;

    const std::unordered_set<ocf::str> java_key_words = {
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

    const std::unordered_set<ocf::str> lava_key_words = {
        "pri", "pro", "dyn", "pub", 
        "lava.define", 
        "lava.std", 
        "lava.include"
    };

}

#endif // OPENLDK_LAVA_DATA_HPP