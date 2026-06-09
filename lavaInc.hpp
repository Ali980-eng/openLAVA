
#include "lavaData.hpp"
#include "lavaStringTools.hpp"
#include "lavaExceptions.hpp"
#include <filesystem>

#pragma once
#ifndef LAVA_INC_HPP
#define LAVA_INC_HPP

namespace sfs = std::filesystem;

namespace lava {

    bool isDefined(const str& line) noexcept {
        for(str element : lava::lava_key_words) {
            if(line.contains(element)) return true; 
        }
        return false;
    }
    
    bool isDefinition(const str& line) noexcept {
        if(isDefined(line)) return false;
        for(char c : line) {
            if(c == ' ' || c == '_') continue;
            if(lava::strTools::starts_with_number(line)) throw lava::exceptions::java_syntax();
        }
    }
    
    bool isObject(const str& line) noexcept;
    bool isFunction(const str& line) noexcept;
    bool isValid(const str& line) noexcept;
    bool ignore(const str& line) noexcept;
    str format(const str& line) noexcept;
    sfs::path source(const sfs::path& file) noexcept;
    sfs::path output(const sfs::path& file) noexcept;

}

#endif // LAVA_INC_HPP