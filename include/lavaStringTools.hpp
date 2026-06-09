#include "lavaData.hpp"
#include <iostream>

#pragma once
#ifndef LAVA_STRTOOLS_HPP
#define LAVA_STRTOOLS_HPP

namespace lava {

    namespace strTools {
        bool starts_with_number(const str& line) noexcept {
            if(line.empty()) return false;
            return std::isdigit(line[0]);
        }

        bool ends_with(const str& line) noexcept {
            if(line.empty()) return false;
            return line.back() == '{';
        }

        bool contains_keyword(const str& line) noexcept {
            for(const str& keyword : lava::java_key_words) {
                if(line.find(keyword) != str::npos) return true;
            }
            return false;
        }

        bool contains_lava_keyword(const str& line) noexcept {
            for(const str& keyword : lava::lava_key_words) {
                if(line.find(keyword) != str::npos) return true;
            }
            return false;
        }
    }
}

#endif // LAVA_STRTOOLS_HPP