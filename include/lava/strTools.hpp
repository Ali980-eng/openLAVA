#include "data.hpp"
#include <iostream>

#pragma once
#ifndef OPENLDK_LAVA_STRTOOLS_HPP
#define OPENLDK_LAVA_STRTOOLS_HPP

namespace lava {

    namespace strTools {
        bool starts_with_number(const ocf::str& line) noexcept {
            if(line.empty()) return false;
            return std::isdigit(line[0]);
        }

        bool ends_with(const ocf::str& line) noexcept {
            if(line.empty()) return false;
            return line.back() == '{';
        }

        bool contains_keyword(const ocf::str& line) noexcept {
            for(const ocf::str& keyword : lava::java_key_words) {
                if(line.find(keyword) != ocf::str::npos) return true;
            }
            return false;
        }

        bool contains_lava_keyword(const ocf::str& line) noexcept {
            for(const ocf::str& keyword : lava::lava_key_words) {
                if(line.find(keyword) != ocf::str::npos) return true;
            }
            return false;
        }
    }
}

#endif // OPENLDK_LAVA_STRTOOLS_HPP